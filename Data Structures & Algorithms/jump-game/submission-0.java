class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        Boolean[] dp = new Boolean[n];

        return jump(0, nums, n, dp);
    }

    private boolean jump(int index, int[] nums, int n, Boolean[] dp) {

        if (index == n - 1) {
            return true;
        }

        if (index >= n || nums[index] == 0) {
            return false;
        }

        if (dp[index] != null) {
            return dp[index];
        }

        for (int i = 1; i <= nums[index]; i++) {
            if (jump(index + i, nums, n, dp)) {
                return dp[index] = true;
            }
        }

        return dp[index] = false;
    }
}