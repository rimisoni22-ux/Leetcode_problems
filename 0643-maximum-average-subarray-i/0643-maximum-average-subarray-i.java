
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int windowsum =0;
         for(int i=0;i<k;i++){
        windowsum+=nums[i];
         }
          int maxSum = windowsum;
           for(int i=k;i<n;i++){
            windowsum+=nums[i];
            windowsum-=nums[i-k];
               maxSum = Math.max(windowsum,maxSum);    
           }
        
        
        return (double) maxSum / k;
    }
}
