package com.twopointers.samedirectionpointers;
import java.lang.reflect.Array;
import java.util.Arrays;

public class RemoveElement {
    static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 2, 3};
        int target = 4;

        int left=0;
       int right=0;
       while (right<arr.length){
           if (arr[right]!=target){
               arr[left]=arr[right];
               left++;
           }
          right++;
       }
        System.out.println(Arrays.toString(arr));
    }
}
