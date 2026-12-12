package com.twopointers.oppositediretionpointers;

public class ContainerWithMostWater {
    public static int mostWater(int[] arr){


        int left=0;
        int maxArea=0;
        int right=arr.length-1;
        while (left<right){
             int min=Math.min(arr[left],arr[right]);
             int width=right-left;
             int currentArea=width*min;
            if (currentArea>maxArea){
                maxArea=currentArea;
            }
             if (arr[left]<arr[right]){
                 left++;
             }else{
                 right--;
             }
        }
        return maxArea;

    }
    public static void main(String[] args){
        int[] arr={1,8,6,2,5,4,8,3,7};
        System.out.println(mostWater(arr));

    }
}
