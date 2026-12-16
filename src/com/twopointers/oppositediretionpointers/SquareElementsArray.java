package com.twopointers.oppositediretionpointers;

import java.util.Arrays;

public class SquareElementsArray {
    public static void main(String[] args){
        int[] arr={-7,-3,2,3,11};
        int[] square=new int[arr.length];
        for (int i=0;i<arr.length;i++){
            square[i]=arr[i]*arr[i];
        }
        int left=0;
        int right=square.length-1;
        while (left<right){
            if (square[left]<square[right]){
                int temp=square[left];
                square[left]=square[right];
                square[right]=temp;
            }
            left++;
            right--;
        }
        Arrays.sort(square);
        System.out.println(Arrays.toString(square));

    }
}
