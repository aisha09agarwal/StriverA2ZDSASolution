package Array_Easy;

import java.util.Scanner;

public class LongestSubarraySumPositiveAndNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int result = findLength(n, arr, k);
        System.out.println(result);
    }

    private static int findLength(int n, int[] arr, int k){
        int count=0, result = 0, countMax = 0;

        for(int i=0; i<n; i++){
            result += arr[i];
            count++;
            if(result == k && countMax < count){
                countMax = count;
            }
        }
        return countMax;
    }
}
