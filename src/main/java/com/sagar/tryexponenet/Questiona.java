package com.sagar.tryexponenet;

import java.util.Arrays;

public class Questiona {

    public static void main(String[] args) {
        int[] arr={2,0,0,1,2,0};

        System.out.println(Arrays.toString(arr));
        int zeroCount=0;
        int oneCount=0;
        int twoCount=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                zeroCount++;
            }
            if(arr[i]==1){
                oneCount++;
            }
            if (arr[i]==2){
                twoCount++;
            }
        }
        int arrayIndex=0;
        int zero=0;
        while(zero<zeroCount){
            arr[arrayIndex]=0;
            zeroCount--;
            arrayIndex++;
        }
        int one=0;
        while(one<oneCount){
            arr[arrayIndex]=1;
            oneCount--;
            arrayIndex++;
        }


        int two=0;
        while(two<twoCount){
            arr[arrayIndex]=2;
            twoCount--;
            arrayIndex++;
        }

        System.out.println(Arrays.toString(arr));



    }
}
