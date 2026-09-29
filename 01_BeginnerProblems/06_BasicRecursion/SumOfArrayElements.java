/*
Problem: Sum of Array Elements
Platform: TakeUforward (TUF)

Problem Statement:
Given an array of integers, find the sum of all its elements using recursion.

Example:
Input: arr = [1, 2, 3, 4, 5]
Output: 15
Explanation: 1 + 2 + 3 + 4 + 5 = 15

Approach:
Use recursion by adding the current element to the sum of
the remaining elements.

Base Case:
If the index reaches the end of the array, return 0.

Time Complexity: O(N)
Space Complexity: O(N)
*/

public class SumOfArrayElements {
        
    public static int sumofarrayelements(int num[],int index){

        if(index==num.length){
            return 0;
        }

        //current element + sum of remaining element 
        return num[index] + sumofarrayelements(num, index+1);
    }
    
    public static void main(String[] args) {
        
        int [] num = {1,2,3,4,5};

        int result = sumofarrayelements(num, 0);
        System.out.println(result);
    }
}