package com.twopointers.oppositediretionpointers;

/**
 * Checks if there exists a pair of elements in a sorted array
 * with a given absolute difference using the same-direction two-pointer approach.
 */
public class RequiredPriceDifference {

    public static boolean isDifferenceFound(int[] prices, int target) {
        if (prices == null || prices.length < 2) {
            return false;
        }
        target = Math.abs(target);

        int left = 0;
        int right = 1;

        while (right < prices.length) {
            if (left == right) {
                right++;
                continue;
            }
            int difference = prices[right] - prices[left];

            if (difference == target) {
                return true;
            } else if (difference < target) {
                right++;
            } else {
                left++;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[] prices = {1, 3, 5, 8, 10, 12};
        int target = 5;
        System.out.println("Difference found: " + isDifferenceFound(prices, target));
    }
}
