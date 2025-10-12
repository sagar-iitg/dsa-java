////package com.sagar.idfc;
////
////
////import java.util.ArrayList;
////import java.util.Arrays;
////import java.util.LinkedHashMap;
////import java.util.List;
////
////public class Interview {
////    public static void main(String[] args) {
////        List<String[]> list=new ArrayList<>();
////        String[] first={"LIB","Ace","B1","7"};
////        String[] second={"Ace","Bob","B1","7"};
////        String[] third={"Bob","LIB","B1","0"};
////        list.add(first);
////        list.add(second);
////        list.add(third);
////
////        fineCollectedFromPerson(list);
////
////
////    }
////
////    public static void fineCollectedFromPerson(List<String[]>input) {
////        //need to sum of last days with person
////        int lateFine = 0;
////
////        //for every book
////        int i;
////        for (i = 0; i < input.size(); i++)
////            System.out.println(Arrays.toString(input.get(i)));
//////           for(String j:str){
//////
//////           }
////        //lateDays=lateDays+Integer.parseInt(daysWithPerson);
////
////        String[] strings = input.get(i);
////        //pseud code
////        for (String j : strings) {
////            System.out.println(j);
////            lateFine = lateFine + Integer.parseInt(j);
////
////        }
////       System.out.println(lateFine);
////    }
////
////
////    //BookName
////    //LinkedHashMap<String,String[] output> answer;
////    String[][] input={{"LIB","Ace","B1","7"},{"LIB","Ace","B1","7"}};
////    LinkedHashMap<String,String[]> map=new LinkedHashMap<>();
////
////    for(int i=0;i<input.length();i++){
////        String bookName=input[2];
////        String daysWithPerson=input[3];
////        String lenderName=input[0];
////        map.put(bookName,new String[]{map.getOrDefault(bookName)[0]+daysWithPerson,lenderName});
////    }
////
////
////
////}
////
////// GroupByBookName
//////Store in LinkedHashMap : key will be bookName
////// Value will be  {sumOfDaysWithPerson,updateLenderNameEveryTime}
////
////
//////
////
////
////
//
//
//package com.sagar.idfc;
//
//import java.util.Arrays;
//import java.util.LinkedHashMap;
//import java.util.Map;
//
//class Pair{
//    public int sum;
//    public String name;
//
//    public Pair(int sum,String name){
//        this.sum=sum;
//        this.name=name;
//    }
//}
//public class Example{
//
//    public static void main(String[] args) {
//        String[][] input={{"LIB","Ace","B1","7"},{"Ace","Bob","B1","7"},{"Bob","LIB","B1","0"}};
//        // LinkedHashMap<String,String[]> map=new LinkedHashMap<>();
//        System.out.println(Arrays.deepToString(input));
//        //BookName
//        //LinkedHashMap<String,String[] output> answer;
//
//        LinkedHashMap<String,Object[]> map=new LinkedHashMap<>();
//        //LinkedHashMap<String,Pair> map=new LinkedHashMap<>();
//
//        for(int i=0;i<input.length;i++){
//
//            String bookName=input[i][2];
//            String daysWithPerson=input[i][3];
//            String lenderName=input[i][0];
//            if(map.containsKey(bookName)){
//                map.put(bookName,new Object[]{ map.get(bookName)[0]+daysWithPerson,lenderName});
//                // map.put(bookName,new Pair( Integer.parseInt(map.get(bookName).name+daysWithPerson),lenderName));
//
//            }else{
//                map.put(bookName,new String[]{daysWithPerson,lenderName});
//            }
//
//
//            // System.out.println(Arrays.toString(map.get("B1")));
//            // System.out.println(map.get(1));
//
//        }
//        System.out.println(Arrays.toString(map.get("B1")));
//
//
//        for(Map.Entry<String,Object[]> entry: map.entrySet())
//            System.out.println(entry.getKey());
//        //System.out.println(entr);
//    }
//}
//
////// GroupByBookName
//////Store in LinkedHashMap : key will be bookName
////// Value will be  {sumOfDaysWithPerson,updateLenderNameEveryTime}
////
////
////b1,{7,LIB}
////b1,14,ACE
////b1,14,BOB
////
////
////b1 bob 4 -- output
//
