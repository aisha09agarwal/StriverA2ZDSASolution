package Array_Easy;

public class MissingNumber {
    public int missingNumber(int[] nums) {
        boolean[] seen = new boolean[nums.length + 1];
        for (int num : nums) {
            if (num <= nums.length) seen[num] = true;
        }
        for (int i = 0; i <= nums.length; i++) {
            if (!seen[i]) return i;
        }
        return -1;
    }
}
