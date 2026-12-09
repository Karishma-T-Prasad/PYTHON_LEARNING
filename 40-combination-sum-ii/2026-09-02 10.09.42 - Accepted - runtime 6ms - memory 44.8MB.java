import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] candidates, int target, int index, List<Integer> currentList, List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(currentList));
            return;
        }
        for (int j = index; j < candidates.length; j++) {
            if (j > index && candidates[j] == candidates[j - 1]) {
                continue;
            }
            if (candidates[j] > target) {
                break;
            }
            currentList.add(candidates[j]);
            backtrack(candidates, target - candidates[j], j + 1, currentList, result);
            currentList.remove(currentList.size() - 1);
        }
    }
}
