
class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {

        int right = 0;
        int left = 0;
        int n = arr.length;
        int sum = 0;
        int count = 0;

        while (right < n) {

            sum += arr[right];

            if (right - left + 1 == k) {

                double avg = (double) sum / k;

                if (avg >= threshold) {
                    count++;
                }

                sum -= arr[left];
                left++;
            }

            right++;
        }

        return count;
    }
}
