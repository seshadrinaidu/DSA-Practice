package com.twopointers.oppositediretionpointers;

public class PairExistWithGivenDifference {
    public static boolean isPairExist(int[] arr,int k){
        boolean status=false;
        int left=0;
        int right=1;
        while (right < arr.length) {
            if (left == right) {
                right++;
                continue;
            }
            int difference = arr[right] - arr[left];

            if (difference == k) {
                return true;
            } else if (difference < k) {
                right++;
            } else {
                left++;
            }
        }
        return status;
    }
    public static void main(String[] args){
        int[] arr={1, 3, 5, 8, 10};
        int k=5;
        System.out.println(isPairExist(arr,k));
    }
}
