package com.twopointers.oppositediretionpointers;

import java.util.Arrays;

/*
 Problem 1. Reverse the Transaction Sequence
 Company style: Infosys / TCS / Wipro
 A financial application stores daily transaction IDs in an integer array. Due to a reporting requirement,
 the transaction sequence must be displayed in reverse chronological order.
 You are given an array of N integers. Reverse the array in-place without creating another array.
 Input:
 [ 10 20 30 40 50 ]
 Output:
 [ 50 40 30 20 10 ]
 Constraints:
 - 1 ≤ N ≤ 10⁵
 - -10⁶ ≤ arr[i] ≤ 10⁶
 */
public class ReverseTransactionSequence {
    static void main(String[] args) {
        int[] arr={10,20,30,40,50};
        System.out.println("Before Reverse: "+ Arrays.toString(arr));
        // Opposite Direction Pointers
        int left=0;
        int right=arr.length-1;

        // While Loop
        while (left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        System.out.println("After Reverse: "+ Arrays.toString(arr));
    }
}
