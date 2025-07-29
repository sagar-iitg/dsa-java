package com.sagar.trie;

class TrieNode{
    TrieNode[] children=new TrieNode[26];
    boolean isEndOfWord=false;
}

public class Trie {

     private final TrieNode root;

    public Trie(){
        root=new TrieNode();
    }

    public void insert(String word){

        TrieNode current=root;

        for(char ch:word.toCharArray()){
            int index=ch-'a';
            if(current.children[index]==null){
                current.children[index]=new TrieNode();
            }
            current=current.children[index];
        }
        current.isEndOfWord=true;

    }


}
