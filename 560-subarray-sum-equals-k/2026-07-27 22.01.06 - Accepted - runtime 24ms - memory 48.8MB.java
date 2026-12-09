import java.util.HashMap;

class Solution {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        int currentSum = 0;
        HashMap<Integer, Integer> prefixSums = new HashMap<>();
        
        // Base case: a prefix sum of 0 has occurred 1 time
        prefixSums.put(0, 1);
        
        for (int num : nums) {
            currentSum += num;
            
            // Check if there is a prefix sum that satisfies (currentSum - prefixSum = k)
            if (prefixSums.containsKey(currentSum - k)) {
                count += prefixSums.get(currentSum - k);
            }
            
            // Record the current prefix sum in the map
            prefixSums.put(currentSum, prefixSums.getOrDefault(currentSum, 0) + 1);
        }
        
        return count;
    }
}
