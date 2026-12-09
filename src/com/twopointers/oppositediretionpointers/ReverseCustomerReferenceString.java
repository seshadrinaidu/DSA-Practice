package com.twopointers.oppositediretionpointers;
/*
 Problem 4. Reverse a Customer Reference String
 Company style: TCS / Infosys / Wipro

 A customer management application stores customer reference codes as strings.
 A new reporting module requires these codes to be displayed in reverse character order.
 Given a string, reverse its characters without using an additional reversed string.
 Input:
 BACKEND
 Output:
 DNEKCAB
 Constraints:
 - 1 ≤ string length ≤ 10⁵
 - String may contain letters, digits and special characters.
 */

public class ReverseCustomerReferenceString {
    public static String reverseReferenceString(String ref){
        if (ref==null || ref.isEmpty()){
            return ref;
        }
        char[] words=ref.toCharArray();
        int left=0;
        int right=words.length-1;
        while (left<right){
            char temp= words[left];
            words[left]=words[right];
            words[right]=temp;
            left++;
            right--;
        }
        return new String(words);
    }
    public static void main(String[] args){
        String name="BACKEND";
        String result=reverseReferenceString(name);
        System.out.println(result);
    }

}
