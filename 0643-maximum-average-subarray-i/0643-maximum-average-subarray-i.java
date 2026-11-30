
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int windowSum = 0;
        int left = 0;
        int right = 0;
        int n = nums.length;

        int maxsum = Integer.MIN_VALUE;

        while (right < n) {
            windowSum += nums[right];

            if (right - left + 1 > k) {
                windowSum -= nums[left];
                left++;
            }

            if (right - left + 1 == k) {
                maxsum = Math.max(windowSum, maxsum);
            }

            right++;
        }

        return (double) maxsum / k;
    }
}
