/*
Problem: Reverse a String
Platform: TakeUforward (TUF)

Problem Statement:
Given a string, reverse it using recursion.

Example:
Input: "hello"
Output: "olleh"

Time Complexity: O(N)
Space Complexity: O(N)
*/

import java.util.Arrays;

public class ReverseString {

    public static void recursion (char[] s,int start , int end)
    {

        if(start>=end){
            return;
        }

        char temp = s[start];
        s[start] = s[end];
        s[end] = temp;

        recursion(s,start + 1, end -1);
    }

    public static void main(String[] args) {
        
        char[] s = {'h','i'};

        recursion (s,0,s.length-1);

        System.out.println(Arrays.toString(s));
    }
    
}