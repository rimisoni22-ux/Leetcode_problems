class Solution {
    public int maxSubarraySumCircular(int[] nums) {   
        int currSumMax = nums[0]; // current sum
        int maxSum = nums[0]; // max sum
        int currSumMin =nums[0];
        int minSum = nums[0];
        int Totalsum =0;
        for (int i = 0; i < nums.length; i++) {
            Totalsum+=nums[i];
            if(i>0){
            //Kadanes algo
            currSumMax = Math.max(nums[i], currSumMax + nums[i]); //extend or start new  subarray
            maxSum= Math.max(maxSum, currSumMax); // update max
            //Reverese Kadanes algo
           currSumMin = Math.min(nums[i], currSumMin+ nums[i]);
            minSum = Math.min(minSum,currSumMin); // update max
            }
          
        }
         if(maxSum<0){
            return maxSum;
           }
        
        return Math.max(maxSum,Totalsum-minSum);
    }
} 













