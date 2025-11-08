package Array_Easy;

public class LargestElementInArray {
    public static void main(String[] args) {
        int[] arr = {1, 6, 8, 10, 7};
        int result = findLargest(arr);
        System.out.println(result);
    }

    private static int findLargest(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
}
