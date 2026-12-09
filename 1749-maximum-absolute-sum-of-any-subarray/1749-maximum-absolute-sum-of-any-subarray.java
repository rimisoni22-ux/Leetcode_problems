class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int currmaxSum = nums[0];
        int maxSum = nums[0];
         int currminSum = nums[0];
        int minSum = nums[0];
         int ans = 0;
         for(int i =1;i<nums.length;i++){
        
            //KADANES 
            currmaxSum = Math.max(nums[i],nums[i]+currmaxSum);
            maxSum = Math.max(currmaxSum,maxSum);
            //REVERSE KADANES 
             currminSum = Math.min(nums[i],nums[i]+currminSum);
             minSum = Math.min(currminSum,minSum);
            
            
         }
           ans = Math.max(maxSum,Math.abs(minSum));
               return ans;
    
        
    }
     
}