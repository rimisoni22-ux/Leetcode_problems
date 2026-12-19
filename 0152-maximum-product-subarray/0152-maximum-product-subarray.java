class Solution {
    public int maxProduct(int[] nums) {
        int maxprod = nums[0];
        int minprod = nums[0];
        int ans = nums[0];
        for(int i =1;i<nums.length;i++){
              // agr neg number aayga to bo maxprod ko chota bna skta hai to minprod ko maxprod bna do 
            if(nums[i]<0){
                int temp = maxprod;
                maxprod = minprod;
                minprod = temp;
            }
            //caluclate maxproduct and minproduct
            maxprod = Math.max(nums[i],nums[i]*maxprod);
            minprod = Math.min(nums[i],nums[i]*minprod);
          
            //dono ka max nikalkar return kar do
            ans = Math.max(ans,maxprod);
        }
        return ans;
     

    }
} 
