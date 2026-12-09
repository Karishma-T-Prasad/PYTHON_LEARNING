class Solution {
    public String reorganizeString(String s) {
        int[] counts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;
        }
        int maxCount = 0, maxChar = 0;
        for (int i = 0; i < 26; i++) {
            if (counts[i] > maxCount) {
                maxCount = counts[i];
                maxChar = i;
            }
        }
        if (maxCount > (s.length() + 1) / 2) return "";
        char[] res = new char[s.length()];
        int idx = 0;
        while (counts[maxChar] > 0) {
            res[idx] = (char) (maxChar + 'a');
            idx += 2;
            counts[maxChar]--;
        }
        for (int i = 0; i < 26; i++) {
            while (counts[i] > 0) {
                if (idx >= res.length) idx = 1;
                res[idx] = (char) (i + 'a');
                idx += 2;
                counts[i]--;
            }
        }
        return new String(res);
    }
}