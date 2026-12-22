package com.twopointers.samedirectionpointers;

import java.util.Arrays;

public class DuplicateZeros {
    public static void main(String[] args) {
        int[] arr={1,0,2,3,0,4,5,0};
        int countZeroes=0;
        for (int i=0;i<arr.length;i++){
            if (arr[i]==0){
                countZeroes++;
            }
        }
        int read=arr.length-1;
        int write=arr.length-1+countZeroes; //  or read + countZeros
        while (read >= 0) {
            if (write < arr.length) {
                arr[write]=arr[read];
            }
            write--;
            if (arr[read] == 0) {
                if (write < arr.length) {
                    arr[write]=0;
                }
                write--;
            }
            read--;
        }
        System.out.println(Arrays.toString(arr));
    }
}
