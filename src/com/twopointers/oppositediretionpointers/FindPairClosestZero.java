package com.twopointers.oppositediretionpointers;

public class FindPairClosestZero {
    public static int[] findClosestPair(int[] arr) {
        if (arr == null || arr.length < 2) {
            return new int[0];
        }
        int left = 0;
        int right = arr.length - 1;
        int bestLeft = 0;
        int bestRight = 0;
        int bestDifference = Integer.MAX_VALUE;
        while (left < right) {
            int currentSum =  arr[left] + arr[right];
            int absoluteDifference = Math.abs(currentSum);
            if (absoluteDifference < bestDifference) {
                bestDifference = absoluteDifference;
                bestLeft = arr[left];
                bestRight = arr[right];
            }
            if (currentSum == 0) {
                break;
            }
            if (currentSum < 0) {
                left++;
            } else {
                right--;
            }
        }
        return new int[]{bestLeft, bestRight};
    }
    public static void main(String[] args) {
        int[] arr = {-8, -3, 1, 4, 6};
        int[] result = findClosestPair(arr);
        if (result.length == 0) {
            System.out.println("No valid pair");
        } else {
            System.out.println(result[0] + " " + result[1]);
        }
    }
}