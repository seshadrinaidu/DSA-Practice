package com.twopointers.oppositediretionpointers;

public class MultiplicationMatchesTarget {
    public static boolean isTargetFound(int[] arr,int target){
        int left=0;
        int right=arr.length-1;
        while (left<right){
            int product=arr[left]*arr[right];
            if (product==target){
                return true;
            }else if (product<target){
                left++;
            }else{
                right--;
            }
        }
        return false;
    }
    public static void main(String[] args){
        int[] arr={1,2,3,4,6};
        int target=12;
        System.out.println(isTargetFound(arr,target));
    }
}
