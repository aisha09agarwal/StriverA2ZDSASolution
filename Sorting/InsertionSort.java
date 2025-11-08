public class InsertionSort {
    public static int[] insertionSort(int[] nums) {
        for(int i=0; i<nums.length - 1; i++){
            if(nums[i]>nums[i+1]){
                int j= i+1;
                while(nums[j]<nums[j-1]){
                    int temp = nums[j];
                    nums[j] = nums[j-1];
                    nums[j-1] = temp;
                    j--;
                }
            }
        }
        return nums;
    }
    public static void main(String args[]){
        int[] arr = {1, 7, 3, 9, 2};
        arr = insertionSort(arr);
        for(int num: arr){
            System.out.print(num + " ");
        }
    }
}
