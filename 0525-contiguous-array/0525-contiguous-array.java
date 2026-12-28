class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
         int longest =0;
         int sum =0;
          map.put(sum,-1);
       for(int i=0;i<nums.length;i++){    
        if(nums[i]==0){
            sum+=1;
        } else{
            sum-=1;
        }
        if(map.containsKey(sum)){
            longest= Math.max(longest,i-map.get(sum));
        }else{
        map.put(sum,i);   
       } 
       }    
 return longest;     
    }
}