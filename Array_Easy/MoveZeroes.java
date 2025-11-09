package Array_Easy;

public class MoveZeroes {
    public void moveZeroes(int[] nums) {
        int j = 1, i=0;
        while(j < nums.length){
            if(nums[i] != 0 ){
                i++;
                j++;
            }
            else if(nums[j] == 0){
                j++;
            }
            else if(nums[i] == 0 && nums[j] != 0){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
                i++;
            }
        }
    }
}
