class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum =0;
        int count =0;
          map.put(sum,1);
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            count+=map.getOrDefault(sum-goal,0);     
            map.put(sum,map.getOrDefault(sum,0)+1); 
        }
        return count;
    }
}


        






    //     return atMost(nums, goal) - atMost(nums, goal - 1);
    // }
    // public int atMost(int[] nums, int goal) {
    //     if (goal < 0) return 0;
    //     int n = nums.length;
    //     int left = 0;
    //     int right = 0;
    //     int count = 0;
    //     int sum = 0;
    //     while (right < n) {
    //         sum += nums[right];
    //         while (sum > goal) {
    //             sum -= nums[left];
    //             left++;
    //        }
    //         count = count + (right - left + 1);
    //         right++;
    //     }
    //     return count;
