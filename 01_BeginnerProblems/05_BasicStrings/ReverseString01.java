/*
 * Problem: Reverse String
 * Platform: LeetCode
 * Problem No.: 344
 * Link: https://leetcode.com/problems/reverse-string/
 
 * Approach:
 * Use two pointers, one at the beginning and one at the end.
 * Swap the characters and move both pointers towards the center.
 
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class ReverseString01 {

    public static void reverseString(char[] s) {

        int left = 0;
        int right = s.length - 1;

        while (left < right) {

            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            left++;
            right--;
        }
    }

      public static void main(String[] args) {

        char[] s = {'h', 'e', 'l', 'l', 'o'};

        reverseString(s);

        System.out.println(s);
    }
}



  