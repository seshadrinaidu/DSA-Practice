package com.twopointers.oppositediretionpointers;

import java.util.Arrays;

/**
 * Finds two indices in a sorted array whose elements add up to the target sum
 * using the opposite-direction two-pointer approach.
 */
public class TargetSalarySum {

    public static int[] findTargetSalarySum(int[] salaries, int target) {
        if (salaries == null || salaries.length < 2) {
            return new int[]{-1, -1};
        }

        int left = 0;
        int right = salaries.length - 1;

        while (left < right) {
            int sum = salaries[left] + salaries[right];

            if (sum == target) {
                return new int[]{left, right};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] salaries = {2, 7, 11, 15, 20};
        int target = 9;

        int[] result = findTargetSalarySum(salaries, target);

        if (result[0] != -1) {
            System.out.println("Indices found: " + Arrays.toString(result));
        } else {
            System.out.println("No pair found for target: " + target);
        }
    }
}
