
class Solution {
    public int subarraySum(int[] nums, int k) {
              HashMap<Integer,Integer> map = new HashMap<>(); 
              int sum =0;
              int count=0;
             map.put(0,1);
             for(int num:nums){
                sum+=num;if(map.containsKey(sum-k)){
                    count+=map.get(sum-k);
                }
                map.put(sum,map.getOrDefault(sum,0)+1);
                
             }
             return count;
    }
}






        // int n = nums.length;
        // int left = 0;
        // int right = 0;
        // int sum = 0;
        // int count = 0;

        // while (left < n) {

        //     right = left;
        //     sum = 0;

        //     while (right < n) {

        //         sum += nums[right];

        //         if (sum == k) {
        //             count++;
        //         }

        //         right++;
        //     }

        //     left++;
        // }

        // return count;
//     }
// }
