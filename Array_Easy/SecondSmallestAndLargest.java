package Array_Easy;
class SecondSmallestAndLargest {
    //Example 1:
    // Input: [1,2,4,7,7,5]
    // Output: Second Smallest : 2
    // 	Second Largest : 5
    // Explanation: The elements are as follows 1,2,3,5,7,7 and hence second largest of these is 5 and second smallest is 2

    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 7, 7, 5};
        int length = arr.length;
        int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
        int secondMax = 0, secondMin = Integer.MAX_VALUE;

        for(int i=0; i<length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
            if(arr[i] < max && arr[i] > secondMax){
                secondMax = arr[i];
            }
            if(arr[i] < min){
                min = arr[i];
            }
            if(arr[i] > min && arr[i] < secondMin){
                secondMin = arr[i];
            }
        }
        System.out.println("Second Smallest Value : "+secondMin);
        System.out.println("Second Largest Value : "+secondMax);
    }
}
