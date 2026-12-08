package com.twopointers.oppositediretionpointers;
/*
 Problem 2. Verify Symmetrical Security Codes
 Company style: Infosys / Accenture
 A security system generates a sequence of numeric verification codes.
 A sequence is considered symmetrical if it reads identically from left to right and
 right to left.
 Given an integer array, determine whether the array is symmetrical.

 Input:
 1 2 3 2 1
 Output:
 Palindrome
 Another test case:
 1 2 3 4
 Output:
 Not Palindrome
 Constraints:
- 1 ≤ N ≤ 10⁵
- -10⁹ ≤ arr[i] ≤ 10⁹
 */

public class VerifySymmetricalSecurityCodes {
    public static boolean isSymmetric(int[] arr){
        // Opposite Direction Pointers
        int left=0;
        int right=arr.length-1;
        while (left<right){
            if (arr[left]!=arr[right]){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args){
        int[] arr={1,2,3,2,1};
        if (isSymmetric(arr)){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not Palindrome");
        }
    }
}
