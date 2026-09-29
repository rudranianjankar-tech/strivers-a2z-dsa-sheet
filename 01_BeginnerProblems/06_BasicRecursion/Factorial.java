/*
Problem: Factorial of a Number
Platform: TakeUforward (TUF)

Problem Statement:
Given an integer N, find the factorial of N using recursion.

Example:
Input: N = 5
Output: 120
Explanation: 5 × 4 × 3 × 2 × 1 = 120

Approach:
Use recursion. The factorial of N can be written as:
factorial(N) = N × factorial(N - 1)

Base Case:
If N == 0 or N == 1, return 1.

Time Complexity: O(N)
Space Complexity: O(N)
*/

public class Factorial {

    public static int factorial(int n){

        if(n==0){
            return 1;
        }

        return n * factorial(n-1);
    }

    public static void main(String[] args) {

        int n = 5;
        System.out.println(factorial(n));
    }
}