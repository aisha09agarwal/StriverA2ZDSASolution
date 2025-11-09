package Array_Easy;
// Input: nums = [3,4,5,1,2]
// Output: true
// Explanation: [1,2,3,4,5] is the original sorted array.
// You can rotate the array by x = 2 positions to begin on the element of value 3: [3,4,5,1,2].
public class CheckSortedAndRotatedArray {
    public boolean check(int[] nums) {
        int count = 0;
        for(int i=0;i <nums.length-1; i++){
            if(nums[i] > nums[i+1]){
                count++;
            }
        }
        if(count == 0){
            return true;
        }else if(count == 1 && (nums[nums.length-1]<= nums[0])){
            return true;
        }
        return false;
    }
}
