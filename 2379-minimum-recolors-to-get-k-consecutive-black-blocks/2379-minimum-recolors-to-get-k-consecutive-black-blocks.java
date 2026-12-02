class Solution {
    public int minimumRecolors(String blocks, int k) {
        int n = blocks.length();
     
        int count = 0;
        int minRecolors = Integer.MAX_VALUE;
        for (int i = 0; i < k; i++) {
            if (blocks.charAt(i) == 'W') {
                count++;
             //minRecolors = count;
            }
        }
        minRecolors=count;
        for (int i = k; i < n; i++) {
            if (blocks.charAt(i) == 'W') {
                count++;
            }
            if (blocks.charAt(i - k) == 'W') {
                count--;
                
            }
            minRecolors = Math.min(count, minRecolors);
        }
        return minRecolors;
    }
}
