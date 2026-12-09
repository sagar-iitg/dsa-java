package com.sagar.stacks;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class NextGreaterElement {

    public static void main(String[] args) {
       // int[] arr={8,6,7,4,9,10,8,12}; //{9,7,9,9,12,12,-1}
        int[] arr={4,3,2,1}; //{9,7,9,9,12,12,-1}
        int[] res=solve(arr);
        System.out.println(Arrays.toString(res));
    }
    private static  int[] solve(int[] arr)
    {
        Deque<Integer> st=new ArrayDeque<>();
        int n=arr.length;
        int[] ans=new int[n];
        Arrays.fill(ans,-1);
        for(int i=0;i<n;i++)
        {
            if(st.isEmpty())
            {
                st.push(i);
            }
            else{

                while( !st.isEmpty() && arr[i]>arr[st.peek()]){
                    int index=st.peek();
                    ans[index]=arr[i];
                    st.pop();
                }
                st.push(i);
            }
        }

        return ans;

    }
}
