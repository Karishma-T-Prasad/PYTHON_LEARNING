import java.util.Arrays;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        // Step 1: Sort the array. Example: [3, 1, 2, 1] becomes [1, 1, 2, 3]
        Arrays.sort(nums);
        
        // Step 2: Look at neighboring elements using a single loop
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                return true; // Found a duplicate next to each other!
            }
        }
        
        return false; // Checked all neighbors and found no matches
    }
}
