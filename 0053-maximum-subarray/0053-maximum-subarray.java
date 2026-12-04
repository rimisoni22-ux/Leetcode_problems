
//kadanes algoritham
class Solution {
    public int maxSubArray(int[] nums) {
        int cs = nums[0]; // current sum
        int ms = nums[0]; // max sum
        for (int i = 1; i < nums.length; i++) {
            cs = Math.max(nums[i], cs + nums[i]); //extend or start new  subarray
            ms = Math.max(ms, cs); // update max
        }
        return ms;
    }
} 














// class Solution {
//     public int maxSubArray(int[] nums) {

//         int n = nums.length;
//         int maxSum = Integer.MIN_VALUE;

//         int[] prefix = new int[n];
//         prefix[0] = nums[0];

//         // Build prefix sum array
//         for (int i = 1; i < n; i++) {
//             prefix[i] = prefix[i - 1] + nums[i];
//         }

//         // Find maximum subarray sum
//         for (int i = 0; i < n; i++) {
//             for (int j = i; j < n; j++) {

//                 int currSum;

//                 if (i == 0) {
//                     currSum = prefix[j];
//                 } else {
//                     currSum = prefix[j] - prefix[i - 1];
//                 }

//                 maxSum = Math.max(maxSum, currSum);
//             }
//         }

//         return maxSum;
//     }
// }
