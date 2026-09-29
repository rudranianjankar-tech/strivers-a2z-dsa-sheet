/*
Problem: Sum of First N Natural Numbers
Platform: TakeUforward (TUF)

Problem Statement:
Given an integer N, return the sum of the first N natural numbers.
Solve the problem using recursion.

Example:
Input: N = 4
Output: 10
Explanation: 1 + 2 + 3 + 4 = 10

Approach:
Use recursion. The sum of first N numbers can be written as:
sum(N) = N + sum(N - 1)

Base Case:
If N == 0, return 0.

Time Complexity: O(N)
Space Complexity: O(N)
*/
public class SumFirstNnumbers {
    
    public static int sumoffirstnnumbers(int n){
        if(n==0){
            return 0;
        }

        return n +sumoffirstnnumbers(n-1);
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(sumoffirstnnumbers(n));
    }
};