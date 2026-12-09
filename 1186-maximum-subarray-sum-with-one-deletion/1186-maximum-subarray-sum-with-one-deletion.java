
class Solution {
    public int maximumSum(int[] arr) {

        int noDelete = arr[0];
        int oneDelete = 0;

        int ans = arr[0];
        for (int i = 1; i < arr.length; i++) {

            // Delete current element OR keep it
            oneDelete = Math.max(noDelete, oneDelete + arr[i]);

            // Normal Kadane
            noDelete = Math.max(arr[i], noDelete + arr[i]);

            // Update answer
            ans = Math.max(ans, Math.max(noDelete, oneDelete));
        }
        return ans;
    }
}
