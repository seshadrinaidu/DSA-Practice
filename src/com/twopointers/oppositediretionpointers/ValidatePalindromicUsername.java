package com.twopointers.oppositediretionpointers;

import java.util.Scanner;

/*
Problem 3. Validate a Palindromic Username
Company style: Infosys / Cognizant

A registration application requires users to create usernames that satisfy a special validation rule.
A username is valid if its characters read identically in both directions.
You are given a string containing uppercase and lowercase English letters.
Determine whether it is a palindrome. Treat uppercase and lowercase characters as different.

Input: LEVEL
Output: Valid

Another test case: Naidu
Output: Invalid

Constraints:
- 1 ≤ length of string ≤ 10⁵
- Only English alphabetic characters
*/

public class ValidatePalindromicUsername {

    public static boolean checkIsPalindromicUsername(String name) {
        // Check for null or completely empty string
        if (name == null || name.isEmpty()) {
            return false;
        }

        int left = 0;
        int right = name.length() - 1;

        while (left < right) {
            // Use charAt() instead of toCharArray() for O(1) space complexity
            if (name.charAt(left) != name.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNext()) {
            String name = scanner.next();
            if (checkIsPalindromicUsername(name)) {
                System.out.println("Valid");
            } else {
                System.out.println("Invalid");
            }
        }

        scanner.close();
    }
}
