package Array_Easy;
// Input: nums = [0,0,1,1,1,2,2,3,3,4]
// Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
// Explanation: Your function should return k = 5, with the first five elements of nums being 0, 1, 2, 3, and 4 respectively.
// It does not matter what you leave beyond the returned k (hence they are underscores).
public class RemoveDuplicatesFromSortedArray {
    public int removeDuplicates(int[] nums) {
        if(nums.length==1 || (nums.length == 2 && nums[0] == nums[1])){
            return 1;
        }else if(nums.length == 2){
            return 2;
        }
        int i = 0;
        int j = 1;
        while(j<nums.length){
            if(nums[i] == nums[j]){
                j++;
            }else{
                int temp = nums[i+1];
                nums[i+1] = nums[j];
                nums[j] = temp;
                i++;
                j++;
            }
        }
        return i+1;
    }
}
