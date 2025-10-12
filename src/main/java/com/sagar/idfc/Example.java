package com.sagar.idfc;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;



public class Example{

    public static void main(String[] args) {
        String[][] input={{"LIB","Ace","B1","7"},
                {"Ace","Bob","B1","7"},
                {"Bob","LIB","B1","0"},
                {"Bob","LIB","B2","10"},{"LIB","ACE","B2","1"},{"Bob","XYZ","B2","1"}};
       // LinkedHashMap<String,String[]> map=new LinkedHashMap<>();
        System.out.println(Arrays.deepToString(input));
            //BookName
    //LinkedHashMap<String,String[] output> answer;

    LinkedHashMap<String,String[]> map=new LinkedHashMap<>();
    //LinkedHashMap<String,Pair> map=new LinkedHashMap<>();

    for(int i=0;i<input.length;i++){

            String bookName=input[i][2];
            String daysWithPerson=input[i][3];
            String lenderName=input[i][0];
            if(map.containsKey(bookName)){
                int x=Integer.parseInt(map.get(bookName)[0])+Integer.parseInt(daysWithPerson);
                map.put(bookName,new String[]{String.valueOf(x),lenderName});
               // map.put(bookName,new Pair( Integer.parseInt(map.get(bookName).name+daysWithPerson),lenderName));

            }else{
                map.put(bookName,new String[]{daysWithPerson,lenderName});
            }


       // System.out.println(Arrays.toString(map.get("B1")));
       // System.out.println(map.get(1));

    }
        //System.out.println(Arrays.toString(map.get("B1")));


       //System.out.println(map.entrySet());
    //map.entrySet().stream().
    for(Map.Entry<String,String[]> entry: map.entrySet())
        System.out.println(entry.getKey()+ " "+ Arrays.toString(entry.getValue()) + " --" +Integer.parseInt(String.valueOf(Integer.parseInt(entry.getValue()[0])-10)) );
       // System.out.println()

    }

}

//// GroupByBookName
////Store in LinkedHashMap : key will be bookName
//// Value will be  {sumOfDaysWithPerson,updateLenderNameEveryTime}
//
//
//b1,{7,LIB}
//b1,14,ACE
//b1,14,BOB
//
//
//b1 bob 4 -- output
