
class Solution {
    public int minimumRecolors(String blocks, int k) {

        int n = blocks.length();
        int left = 0;
        int right = 0;
        int count = 0;
        int minRecolors = Integer.MAX_VALUE;

        while (right < n) {

            // Count white blocks
            if (blocks.charAt(right) == 'W') {
                count++;
            }

            // Check when window size becomes k
            if (right - left + 1 == k) {

                minRecolors = Math.min(minRecolors, count);

                // Remove outgoing element
                if (blocks.charAt(left) == 'W') {
                    count--;
                }

                left++;
            }

            right++;
        }

        return minRecolors;
    }
}
