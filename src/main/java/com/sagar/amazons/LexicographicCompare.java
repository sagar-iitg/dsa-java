package com.sagar.amazons;

import java.sql.Struct;

public class LexicographicCompare {
    public static void main(String[] args) {
        System.out.println(bigger("zb", "za"));      // zb
        System.out.println(bigger("z", "za"));       // za
        System.out.println(bigger("zz", "zyyyyy"));  // zz
//        System.out.println("-----");
//        System.out.println(lexicographicallyLarger("zb", "za"));      // zb
//        System.out.println(lexicographicallyLarger("z", "za"));       // za
//        System.out.println(lexicographicallyLarger("zz", "zyyyyy"));  // zz
    }
    static String lexicographicallyLarger(String a, String b) {
        if (a.compareTo(b) >= 0) {
            return a;
        } else {
            return b;
        }
    }
    static String bigger(String a,String b)
    {
        int i=0;
        int len1=a.length();
        int len2=b.length();
        int n= Math.min(len1, len2);
        while(i<n)
        {
            if(a.charAt(i)>b.charAt(i))
            {
                return a;
            }else if(a.charAt(i)<b.charAt(i)){
                return b;
            }
            i++;
        }
         return len1>len2?a:b;
    }
}
