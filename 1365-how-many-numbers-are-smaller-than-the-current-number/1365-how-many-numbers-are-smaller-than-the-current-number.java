class Solution {
       public int[] smallerNumbersThanCurrent(int[] nums) {
        int n = nums.length;
        TreeMap<Integer,Integer> freqMap = new TreeMap<>();
        for(int num:nums){
            freqMap.put(num,freqMap.getOrDefault(num,0)+1);
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        int countSofar=0;
        for(Map.Entry<Integer,Integer> entry :freqMap.entrySet()){
        int number = entry.getKey();
        int frequency = entry.getValue();
        map.put(number,countSofar);
        countSofar+=frequency;
        }
        int[] result = new int[n];
        for(int i=0;i<n;i++){
            result[i] = map.get(nums[i]);
        }
        return result;
      
     }
}

