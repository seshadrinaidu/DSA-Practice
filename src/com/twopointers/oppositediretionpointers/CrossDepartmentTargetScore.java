package com.twopointers.oppositediretionpointers;
public class CrossDepartmentTargetScore {

    public static boolean isTargetFound(int[] deptA, int[] deptB, int target) {
        if (deptA == null || deptB == null || deptA.length == 0 || deptB.length == 0) {
            return false;
        }
        int left = 0;
        int right = deptB.length - 1;
        while (left < deptA.length && right >= 0) {
            int sum = deptA[left] + deptB[right];
            if (sum == target) {
                return true;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[] deptA = {1, 3, 5, 7};
        int[] deptB = {2, 4, 6, 8, 10};
        int target = 9;
        System.out.println("Target found: " + isTargetFound(deptA, deptB, target));
    }
}
