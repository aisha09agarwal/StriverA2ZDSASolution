package Array_Easy;
import java.util.*;

class LongestSubarrayWithGivenSumPositive {
    // Example 1:
    // Input Format: N = 3, k = 5, array[] = {2,3,5}
    // Result: 2
    // Explanation: The longest subarray with sum 5 is {2, 3}. And its length is 2.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int result = findLengthOfPositiveSubarray(n, arr, k);
        System.out.println(result);
    }

    private static int findLengthOfPositiveSubarray(int n, int[] arr, int k){
        int count=0, result = 0, countMax = 0;

        for(int i=0; i<n; i++){
            if(arr[i] + result == k){
                count++;
                if(countMax < count){
                    countMax = count;
                    count = 0;
                    result = 0;
                }
            }else if(arr[i] + result > k){
                count = 1;
                result += arr[i];
            }else{
                result += arr[i];
                count++;
            }
        }
        return countMax;
    }
}
