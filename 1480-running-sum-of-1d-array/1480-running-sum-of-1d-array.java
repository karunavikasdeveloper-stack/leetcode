class Solution {
    public int[] runningSum(int[] nums) {
        // Start from index 1 since index 0 doesn't change
        for (int i = 1; i < nums.length; i++) {
            // Add the previous running sum to the current element
            nums[i] += nums[i - 1];
        }
        return nums;
    }
}
