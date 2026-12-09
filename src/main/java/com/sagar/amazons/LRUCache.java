package com.sagar.amazons;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {


    private static class Node{

        int key,value;
        Node prev,next;


        public Node(int key, int value) {
            this.key = key;
            this.value = value;
        }

        @Override
        public String toString() {
            return "Node{" +
                    "key=" + key +
                    ", value=" + value+
                    '}';
        }
    }

    int capacity;
    Map<Integer,Node> cacheMap;
    Node head=new Node(0,0);
    Node tail=new Node(0,0);

    public LRUCache(int capacity) {
        this.capacity = capacity;
        cacheMap=new HashMap<>();
        head.next=tail;
        tail.prev=head;
    }

    void put(int key,int value)
    {
        if(capacity==0) return;
        Node node = cacheMap.get(key);
        //means key already exist in cacheMap -- only need to updateValue and add in the
        // lastPosition that node
        if(node!=null){
            node.value=value;
            removeNode(node);
            addLastBeforeTail(node);
            return;
        }
        if(capacity==cacheMap.size()){
            Node  remove=head.next;
            removeNode(remove);
            cacheMap.remove(remove.key);
        }
        Node newNode=new Node(key,value);
        cacheMap.put(key,newNode);
        addLastBeforeTail(newNode);
    }

    int get(int key){
        Node node = cacheMap.get(key);
        if(node!=null){
            removeNode(node);
            addLastBeforeTail(node);
            return node.value;
        }
        return -1;

    }
    void removeNode(Node node){

        Node next=node.next;
        Node prev=node.prev;
        prev.next=next;
        next.prev=prev;
    }
    void addLastBeforeTail(Node node)
    {
        Node curr=tail.prev;
        node.prev=curr;
        curr.next=node;
        node.next=tail;
        tail.prev=node;

    }

    @Override
    public String toString() {
        return "LRUCache{" +
                "capacity=" + capacity +
                ", cacheMap=" + cacheMap +
                '}';
    }

    public static void main(String[] args) {

        LRUCache lruCache=new LRUCache(2);
        lruCache.put(1,10);
        lruCache.put(2,20);
        System.out.println(lruCache);
        lruCache.put(3,10);
        System.out.println(lruCache);
        //lruCache.get(1);
        //System.out.println(lruCache);

    }
}
