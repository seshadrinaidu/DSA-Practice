package com.twopointers.oppositediretionpointers;
import java.util.Arrays;

public class ThreeSum {
    static void main(String[] args) {
        int[] arr={-1,-1,0,1,2};
        Arrays.sort(arr);
        for (int i=0;i<arr.length-2;i++){
           int left=i+1;
           int right=arr.length-1;
            if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }
            while (left < right ){
               int tripletSum=arr[i]+arr[left]+arr[right];
                   if (tripletSum==0){

                       System.out.println(arr[i]+","+arr[left]+","+arr[right]);
                       left++;
                       right--;
                       while (left < right && arr[left] == arr[left - 1]) {
                           left++;
                       }
                       while (left < right && arr[right] == arr[right + 1]) {
                           right--;
                       }
                   }
                   else if (tripletSum<0){
                       left++;

                   }else {
                       right--;
                   }
            }
        }
    }
}
