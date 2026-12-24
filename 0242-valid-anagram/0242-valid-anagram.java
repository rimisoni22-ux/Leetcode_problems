import java.util.*;

class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> hm = new HashMap<>();

        // Count frequency of s
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            hm.put(ch, hm.getOrDefault(ch, 0) + 1);
        }

        // Decrease frequency using t
        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);

            if (!hm.containsKey(ch)) {
                return false;
            }

            hm.put(ch, hm.get(ch) - 1);
        }

        // Check frequency using keySet()
        for (Character key : hm.keySet()) {
            if (hm.get(key) != 0) {
                return false;
            }
        }

        return true;
    }
}