import java.util.ArrayList;
import java.util.List;
class Solution {
    private static final String[] MAPPING = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return res;
        }
        backtrack(res, new StringBuilder(), digits, 0);
        return res;
    }

    private void backtrack(List<String> res, StringBuilder curr, String digits, int index) {
        if (index == digits.length()) {
            res.add(curr.toString());
            return;
        }
        String letters = MAPPING[digits.charAt(index) - '0'];
        for (int i = 0; i < letters.length(); i++) {
            curr.append(letters.charAt(i));
            backtrack(res, curr, digits, index + 1);
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}