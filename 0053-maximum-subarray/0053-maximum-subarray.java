//kadanes algoritham
class Solution {
    public int maxSubArray(int[] nums) {
        int  currsum = nums[0];
        int maxsum = nums[0];
        for(int i=1;i<nums.length;i++){
        currsum = Math.max(nums[i],nums[i]+currsum);
        maxsum = Math.max(currsum,maxsum);
        }
        return maxsum;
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
