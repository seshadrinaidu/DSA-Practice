package com.twopointers.oppositediretionpointers;

public class ClosestPair {
    public static void findClosestPair(int[] arr,int target){
        if (arr.length<=0|| target==0){
            return;
        }
        int left=0;
        int right=arr.length-1;

        int bestLeft=0;
        int bestRight=0;
        int bestDifference=Integer.MAX_VALUE;
        while (left<right){
            int sum=(arr[left]+arr[right]);
            int currentDifference=Math.abs(target-sum);
            if (currentDifference<bestDifference){
                bestDifference=currentDifference;
                bestLeft=arr[left];
                bestRight=arr[right];
            }
            if (sum==target){
                break;
            }
            if (sum<target){
                left++;
            }else{
                right--;
            }
        }
        System.out.println(bestLeft+" "+bestRight);

    }
    public static void main(String[] args){
        int[] arr={1,4,6,8,10};
        int target=15;
        findClosestPair(arr,target);
    }
}
