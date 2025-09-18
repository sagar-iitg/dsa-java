package com.sagar.tryexponenet;

import java.util.Arrays;

public class Question2 {

    public static void main(String[] args) {
        int[] arr = {1,0};
        //int[] arr={1,1,1,0,0,0,2,2};
        //1,1,1,0,0,0,2,2
        //1st unchanged
        //
         //              mid=3.start=0
        //0,1,1,1,0,0,2,2  -- 4  mid=4,start=1
        //0,0,1,1,1,2,2 --   5th  mid=5,start=2
        //                mi
        //{1,0}
        //start=0;
        //mid=0;
        //end=1
        //-- start=0.mid=1,end=1
        //

        System.out.println(Arrays.toString(arr));
        int n=arr.length;
        int start=0;
        int mid=0;
        int end=arr.length-1;

        while (mid<=end){
            if(arr[mid]==2){
                swap(arr,mid,end);
                end--;
                continue;

            }
            if(arr[mid]==0){
                swap(arr,mid,start);
                mid++;
                start++;
                continue;
            }
             if(arr[mid]==1){
                mid++;
                continue;
            }
        }
        System.out.println("After");
        System.out.println(Arrays.toString(arr));

    }

    static void swap(int[] arr,int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }


}
