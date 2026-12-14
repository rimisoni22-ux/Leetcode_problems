class Solution {
    public String reverseWords(String s) {
        // trim leading & trailing spaces
        s = s.trim();
        // split by one or more spaces
        String[] words = s.split("\\s+");
        // reverse and build result
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i > 0) sb.append(" ");
        }
        return sb.toString();
    }
}
