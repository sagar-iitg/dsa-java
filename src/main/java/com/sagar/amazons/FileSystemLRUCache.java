package com.sagar.amazons;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class FileSystemLRUCache {

    private static class Node {
        final Path key;
        final byte[] content;
        Node prev, next;

        Node(Path key, byte[] content) {
            this.key = key;
            this.content = content;
        }
    }

    private final long capacityBytes;
    private long usedBytes;

    private final Map<Path, Node> cacheMap = new HashMap<>();
    private final Node head = new Node(null, null);
    private final Node tail = new Node(null, null);

    public FileSystemLRUCache(long capacityBytes) {
        if (capacityBytes < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative");
        }

        this.capacityBytes = capacityBytes;
        head.next = tail;
        tail.prev = head;
    }

    public byte[] get(Path path) throws IOException {
        Path key = path.toAbsolutePath();
        Node node = cacheMap.get(key);

        // Cache hit: reposition the SAME node and return its content.
        if (node != null) {
            removeNode(node);
            addLastBeforeTail(node);
            return node.content.clone();
        }

        // Cache miss: read the file before evicting anything.
        byte[] content = Files.readAllBytes(key);

        // The caller can still read a file that is too large to cache.
        if (capacityBytes == 0 || content.length > capacityBytes) {
            return content;
        }

        // Evict as many old files as needed to make room.
        while (content.length > capacityBytes - usedBytes) {
            Node oldest = head.next;
            removeNode(oldest);
            cacheMap.remove(oldest.key);
            usedBytes -= oldest.content.length;
        }

        Node newNode = new Node(key, content);
        cacheMap.put(key, newNode);
        addLastBeforeTail(newNode);
        usedBytes += content.length;

        // Give the caller a copy so it cannot modify the cached bytes.
        return content.clone();
    }

    private void removeNode(Node node) {
        Node next = node.next;
        Node prev = node.prev;

        prev.next = next;
        next.prev = prev;
    }

    private void addLastBeforeTail(Node node) {
        Node curr = tail.prev;

        curr.next = node;
        node.prev = curr;
        node.next = tail;
        tail.prev = node;
    }
    public static void main(String[] args) throws IOException {
        Path directory = Files.createTempDirectory("lru-test");
        Path fileA = directory.resolve("a.txt");
        Path fileB = directory.resolve("b.txt");
        Path fileC = directory.resolve("c.txt");
        Path fileD = directory.resolve("d.txt");

        try {
            Files.writeString(fileA, "AA");     // 2 bytes
            Files.writeString(fileB, "BB");     // 2 bytes
            Files.writeString(fileC, "CCC");    // 3 bytes
            Files.writeString(fileD, "DDDDD");  // 5 bytes

            FileSystemLRUCache cache = new FileSystemLRUCache(6);

            // 1. First read of A and B comes from disk.
            String firstRead = new String(cache.get(fileA), StandardCharsets.UTF_8);
            cache.get(fileB);
            check(firstRead.equals("AA") && cache.usedBytes == 4,
                    "A and B are cached using 4 bytes");

            // 2. Change A on disk. A cache hit should still return "AA".
            Files.writeString(fileA, "XX");
            String secondRead = new String(cache.get(fileA), StandardCharsets.UTF_8);
            check(secondRead.equals("AA"),
                    "Reading A again returns its cached content");

            // 3. Reading A made it recent. B is now the oldest.
            cache.get(fileC);
            check(!cache.cacheMap.containsKey(fileB.toAbsolutePath())
                            && cache.cacheMap.containsKey(fileA.toAbsolutePath())
                            && cache.usedBytes == 5,
                    "Adding C evicts B and keeps A");

            // 4. D needs 5 bytes. Evicting A alone frees too little.
            cache.get(fileD);
            check(cache.cacheMap.size() == 1
                            && cache.cacheMap.containsKey(fileD.toAbsolutePath())
                            && cache.usedBytes == 5,
                    "Adding D evicts both A and C");

            // 5. A was evicted, so the next read sees the updated disk content.
            String thirdRead = new String(cache.get(fileA), StandardCharsets.UTF_8);
            check(thirdRead.equals("XX"),
                    "Reading A after eviction returns the updated disk content");

        } finally {
            Files.deleteIfExists(fileA);
            Files.deleteIfExists(fileB);
            Files.deleteIfExists(fileC);
            Files.deleteIfExists(fileD);
            Files.deleteIfExists(directory);
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
        System.out.println("PASS - " + message);
    }
}