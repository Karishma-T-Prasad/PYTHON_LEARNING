class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int[] s1Counts = new int[26];
        int[] s2Counts = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            s1Counts[s1.charAt(i) - 'a']++;
            s2Counts[s2.charAt(i) - 'a']++;
        }

        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (s1Counts[i] == s2Counts[i]) {
                matches++;
            }
        }

        for (int right = s1.length(); right < s2.length(); right++) {
            if (matches == 26) {
                return true;
            }

            // Slide window: Add right character
            int rIdx = s2.charAt(right) - 'a';
            s2Counts[rIdx]++;
            if (s2Counts[rIdx] == s1Counts[rIdx]) {
                matches++;
            } else if (s2Counts[rIdx] == s1Counts[rIdx] + 1) {
                matches--;
            }

            // Slide window: Remove left character
            int lIdx = s2.charAt(right - s1.length()) - 'a';
            s2Counts[lIdx]--;
            if (s2Counts[lIdx] == s1Counts[lIdx]) {
                matches++;
            } else if (s2Counts[lIdx] == s1Counts[lIdx] - 1) {
                matches--;
            }
        }

        return matches == 26;
    }
}
