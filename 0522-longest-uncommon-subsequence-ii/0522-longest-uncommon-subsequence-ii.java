public class Solution {
    public int findLUSlength(String[] strs) {
        int maxLen = -1;
        int n = strs.length;

        for (int i = 0; i < n; i++) {
            if (strs[i].length() <= maxLen) {
                continue;
            }

            boolean isUncommon = true;
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    continue;
                }
                if (isSubsequence(strs[i], strs[j])) {
                    isUncommon = false;
                    break;
                }
            }

            if (isUncommon) {
                maxLen = strs[i].length();
            }
        }

        return maxLen;
    }

    private boolean isSubsequence(String s, String t) {
        if (s.length() > t.length()) {
            return false;
        }
        int i = 0;
        int j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == s.length();
    }
}