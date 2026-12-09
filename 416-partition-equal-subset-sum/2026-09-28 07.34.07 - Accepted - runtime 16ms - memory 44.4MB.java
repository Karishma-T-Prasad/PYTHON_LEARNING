import java.util.Arrays;

class Solution {
    public boolean canPartition(int[] nums) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        if (totalSum % 2 != 0) return false;
        int target = totalSum / 2;
        Arrays.sort(nums);
        if (nums[nums.length - 1] > target) return false;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int i = nums.length - 1; i >= 0; i--) {
            int num = nums[i];
            for (int j = target; j >= num; j--) {
                if (dp[j - num]) {
                    dp[j] = true;
                }
            }
            if (dp[target]) return true;
        }
        return dp[target];
    }
}