class Solution {
    public boolean isAnagram(String s, String t) {
        //  Check string lengths
        if (s.length() != t.length()) {
            return false;
        }
        //  Create frequency array
        int[] count = new int[26];
        //  Count characters of both strings
        for (int i = 0; i < s.length(); i++) {
            // Increase frequency of s
            count[s.charAt(i) - 'a']++;
            // Decrease frequency of t
            count[t.charAt(i) - 'a']--;
        }
        // Check all frequencies
        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) {
                return false;
            }
        }
    
        return true;
    }
}