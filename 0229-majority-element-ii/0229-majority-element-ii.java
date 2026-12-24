class Solution {
    public List<Integer> majorityElement(int[] nums) {
         int n = nums.length;
         HashMap<Integer,Integer> hm = new HashMap<>();
          for(int i=0;i<n;i++){
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
            
          }
        List<Integer> ll  = new ArrayList<>();
        for(Integer key :hm.keySet()){
            if(hm.get(key)>n/3){
                ll.add(key);
            }
        }
        return  ll;

        
    }
}