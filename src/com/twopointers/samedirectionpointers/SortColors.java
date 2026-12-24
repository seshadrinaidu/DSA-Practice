package com.twopointers.samedirectionpointers;

import java.util.Arrays;

public class SortColors {
    static void main(String[] args) {
        int[] colors={2,0,2,1,1,0};
        int low=0;
        int mid=0;
        int high=colors.length;
        while (mid<high){
            if (colors[mid]==0){
                int temp=colors[low];
                colors[low]=colors[mid];
                colors[mid]=temp;
                low++;
                mid++;
            } else if
            (colors[mid]==1){
                mid++;
            } else{
                int temp=colors[high-1];
                colors[high-1]=colors[mid];
                colors[mid]=temp;
                high--;
            }
        }
        System.out.println(Arrays.toString(colors));
    }
}
