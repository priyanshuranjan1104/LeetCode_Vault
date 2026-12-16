class Solution {
    public int longestSubarray(int[] nums) {
        int ans = 1, prevOriginal = 0, original = 1, replaced = 1;
        for (int i = 1; i < nums.length; i++) {
            replaced = Math.max(
                nums[i - 1] <= nums[i] ? replaced + 1 : 2,
                i >= 2 && nums[i - 2] <= nums[i] ? prevOriginal + 2 : 2
            );
            ans = Math.max(ans, Math.max(original + 1, replaced));
            prevOriginal = original;
            original = nums[i - 1] <= nums[i] ? original + 1 : 1;
        }
        return ans;
    }
}