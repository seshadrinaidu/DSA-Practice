package com.twopointers.samedirectionpointers;

import java.util.Arrays;

public class RemoveDuplicatesFromSortedArrayII {
    public static int remove(int[] arr){
        if (arr == null) return 0;
        if (arr.length <= 2) return arr.length;
        int read=2;
        int write=2;
        while (read<arr.length) {
            if (arr[read] != arr[write - 2]) {
                arr[write] = arr[read];
                write++;
            }
          read++;
        }
        return write;
    }
    static void main(String[] args) {
        int[] arr={1,1,1,2,2,3};
        System.out.println(remove(arr));
    }
}
