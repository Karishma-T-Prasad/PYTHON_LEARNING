import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates, target, new ArrayList<>(), 0, result);
        return result;
    }
    private void backtrack(int[] candidates, int remain, List<Integer> combo, int start, List<List<Integer>> result) {
        if (remain == 0) {
            result.add(new ArrayList<>(combo));
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            if (remain - candidates[i] < 0) {
                break;
            }
            combo.add(candidates[i]);
            backtrack(candidates, remain - candidates[i], combo, i, result);
            combo.remove(combo.size() - 1);
        }
    }
}