/*
Problem: Check Palindrome String
Platform: TakeUforward (TUF)

Problem Statement:
Given a string, check whether it reads the same forward and backward.

Example:
Input: "madam"
Output: true

Approach:
Use two pointers from both ends and compare characters while moving inward.

Time Complexity: O(N)
Space Complexity: O(n)
*/

public class CheckPalindromeString {

    public static boolean checkPalindrome(String s, int start, int end) {

        // Base case
        if (start >= end) {
            return true;
        }

        // If characters don't match
        if (s.charAt(start) != s.charAt(end)) {
            return false;
        }

        // Recursive call
        return checkPalindrome(s, start + 1, end - 1);
    }

    static boolean isPalindrome(String s) {
        return checkPalindrome(s, 0, s.length() - 1);
    }

    public static void main(String[] args) {

        String s = "madam";

        boolean result = isPalindrome(s);

        System.out.println(result);
    }
}