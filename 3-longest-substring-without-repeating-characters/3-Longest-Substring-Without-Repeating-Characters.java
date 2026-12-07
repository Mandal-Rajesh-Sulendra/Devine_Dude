class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {
            boolean[] seen = new boolean[128];
            int len = 0;

            for (int j = i; j < s.length(); j++) {
                char c = s.charAt(j);
                if (seen[c]) break;
                seen[c] = true;
                len++;
            }

            maxLen = Math.max(maxLen, len);
        }

        return maxLen;
    }
}