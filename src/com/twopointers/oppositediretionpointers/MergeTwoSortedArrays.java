package com.twopointers.oppositediretionpointers;
import java.util.Arrays;

public class MergeTwoSortedArrays {
    public static void main(String[] args){
        int[] arr1 = {1, 5, 9, 10};
        int[] arr2 = {2, 3, 8};

        int left= arr1.length-1;
        int right=0;
        while (left>=0&&right<arr2.length){
            if (arr1[left]>arr2[right]){
                int temp=arr1[left];
                arr1[left]=arr2[right];
                arr2[right]=temp;
                left--;
                right++;
            }else{
                break;
            }

        }
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));

    }
}
