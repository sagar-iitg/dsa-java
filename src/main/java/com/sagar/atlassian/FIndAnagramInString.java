package com.sagar.atlassian;

import  java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FIndAnagramInString {


    public static void main(String[] args) {
        String mainStr = "hellothere";
        List<String> words = Arrays.asList("he", "her", "hellothere","hellotherexfd","hero", "ehl", "tree");

        boolean ans = containsAnagram(mainStr, "he");
        System.out.println(ans);
//        for(String word:words){
//            if (containsAnagram(mainStr, word)) {
//                //System.out.println("Anagram found for word: " + word);
//            }
//        }
    }

    private static boolean containsAnagram(String mainStr,String word){

        if(word.length()>mainStr.length()) return  false;
        Map<Character, Integer> wordMap = buildFreqMap(word);

        Map<Character, Integer> windowMap = new HashMap<>();
        //System.out.println(mainStr);
        //System.out.println(word);

        for(int i=0;i<word.length();i++){
            windowMap.put(mainStr.charAt(i),windowMap.getOrDefault(mainStr.charAt(i),0)+1);
        }
        //System.out.println(wordMap);
        //System.out.println(windowMap);
        // Compare first window
        if(windowMap.equals(wordMap)) return true;

        // Slide the window one character at a time
        // sliding window

        for (int i = word.length(); i < mainStr.length(); i++) {
            char newChar = mainStr.charAt(i);               // new character entering window
            char oldChar = mainStr.charAt(i - word.length());  // old character leaving window

            // Add new char
            windowMap.put(newChar, windowMap.getOrDefault(newChar, 0) + 1);

            // Remove old char
            windowMap.put(oldChar, windowMap.get(oldChar) - 1);
            if (windowMap.get(oldChar) == 0) {
                windowMap.remove(oldChar);
            }

            // Compare maps
            if (windowMap.equals(wordMap)) {
                return true;
            }
        }



        return false;
    }



    private static  Map<Character, Integer> buildFreqMap(String word){

        Map<Character, Integer> map =new HashMap<>();
        for(int i=0;i<word.length();i++){
            map.put(word.charAt(i),map.getOrDefault(word.charAt(i),0)+1);
        }
        return map;
     }


}
