package com.twopointers.samedirectionpointers;

import java.util.Arrays;

public class MoveZeroes {
    static void main(String[] args) {
        int[] arr = {1, 2, 0, 3, 0, 4};
        int left = 0;
        int right = 0;
        while (right<arr.length){
            if (arr[right]!=0){
                int temp=arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                left++;
            }
            right++;
        }
        System.out.println(Arrays.toString(arr));
    }
}
