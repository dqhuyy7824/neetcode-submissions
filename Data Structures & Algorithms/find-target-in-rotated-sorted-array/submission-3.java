class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int index = left + (right - left) / 2;

            if (nums[index] == target) return index;
            if (nums[left] == target) return left;
            if (nums[right] == target) return right;

            if (nums[index] < nums[right]) {
                if (nums[index] < target && target < nums[right]) left = index + 1; 
                else right = index - 1;
                
            }
            else {
                if (nums[left] < target && target < nums[index]) right = index - 1; 
                else left = index + 1;
            }             
        }

        return -1;
    }
}
