public class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] lastIndex = new int[128]; // ASCII characters
        int left = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            // Move left pointer to avoid duplicates
            left = Math.max(left, lastIndex[c]);

            maxLen = Math.max(maxLen, right - left + 1);

            // Store next position of character
            lastIndex[c] = right + 1;
        }

        return maxLen;
    }
}