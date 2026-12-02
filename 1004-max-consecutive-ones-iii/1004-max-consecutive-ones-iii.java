class Solution {
    public int longestOnes(int[] nums, int k) {
         int n = nums.length;
      int countzero =0;
       int left = 0;
    int right=0;
       int maxlen =0;
        while(right<n){
            if(nums[right]==0){
                countzero++;
            }
            if(countzero>k){
                if(nums[left]==0){
                    countzero--;
                  
                }
                  left++;
             }
         
             maxlen = Math.max(maxlen,right-left+1);
 right++;  
        }
         return maxlen;
  
        }
     
    
}