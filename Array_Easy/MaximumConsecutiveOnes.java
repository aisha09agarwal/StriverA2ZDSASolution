// Problem Statement: Given an array that contains only 1 and 0 return the count of maximum consecutive ones in the array.

// Examples:

// Example 1:

// Input: prices = {1, 1, 0, 1, 1, 1}

// Output: 3

package Array_Easy;

public class MaximumConsecutiveOnes{
    public static void main(String[] args) {
        int[] prices = {1, 1, 0, 1, 1, 0, 1, 1, 1, 1};
        int n = countConsecutives(prices);
        System.out.println(n);
    }

    private static int countConsecutives(int[] prices){
        int max = 0, count = 0;
        for(int i=0; i<prices.length; i++){
            if(prices[i] == 1){
                count++;
            }
            else{
              count = 0;  
            }
            max = Math.max(count, max);
        }
        return max;
    }
}