package com.sagar.stacks;

import com.sagar.java.concepts.shallowCopy.p1.A;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class NextSmallerElement {

    public static void main(String[] args) {
        int[] arr={7,9,12,10,14,8,3,6,9};
        int[] res=solve(arr);
        System.out.println(Arrays.toString(res));
    }

    private static int[] solve(int[] arr)
    {

        int n=arr.length;
        int[] ans=new int[n];
        Arrays.fill(ans,-1);
        Deque<Integer> st=new ArrayDeque<>();

        for(int i=0;i<arr.length;i++)
        {
            if(st.isEmpty()){
                st.push(i);
            }else{

                while(!st.isEmpty() &&  arr[st.peek()] > arr[i])
                {
                    int index=st.pop();
                    ans[index] =arr[i];
                }
                st.push(i);
            }
        }

        return ans;
    }
}
