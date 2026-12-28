
   class Solution {
        // brute force approach
        // for(int i=0;i<n;i++){
        //     for(int j=i+1;j<n;j++){
        //     if(nums[i]+nums[j]==target){
        //     return new int [] {i,j};
        //     }
        // }
        //    
    //    return  new int[]{};


    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> hashmap = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int  diff = target-nums[i];
            if(hashmap.containsKey(diff)){
                return new int[]{hashmap.get(diff),i};
            }
            hashmap.put(nums[i],i);
        }
        return new int[]{};
    }
   }



        // int left = 0;
        // int right = nums.length - 1;

        // while (left < right) {
        //     int sum = nums[left] + nums[right];

        //     if (sum == target) {
        //         return new int[]{left, right};
        //     } 
        //     else if (sum < target) {
        //         left++;
        //     } 
        //     else {
        //         right--;
        //     }
        // }

        // return new int[]{-1, -1};
 

