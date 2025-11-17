//without two pointers
import java.util.Arrays;

class Solution {
    public int[] sortedSquares(int[] nums) {

        for (int i = 0; i < nums.length; i++) {
            nums[i] = nums[i] * nums[i];
        }

        Arrays.sort(nums);
        return nums;
    }
}

// with two pointers

class Solution2 {
    public int[] sortedSquares(int[] nums) {
        int []res = new int[nums.length];

        int i = 0;
        int j = nums.length - 1;
        int k = nums.length - 1;

        while(i<=j){
            if(Math.abs(nums[i]) > Math.abs(nums[j])){
                res[k] = nums[i] * nums[i];
                i++;
            }
            else{
                res[k] = nums[j] * nums[j];
                j--;
            }
            k--;
        }
        return res;
    }
}
