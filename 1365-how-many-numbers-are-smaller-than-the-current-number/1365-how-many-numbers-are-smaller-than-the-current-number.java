class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
         HashMap<Integer,Integer> freqMap = new HashMap<>();
     
     int n = nums.length;
        for(int num:nums){
            freqMap.put(num,freqMap.getOrDefault(num,0)+1);
          }

          int [] uniqueArr = new int[freqMap.size()];
          int index =0;
          for(int key:freqMap.keySet()){
            uniqueArr[index++]= key;
          }
          Arrays.sort(uniqueArr);
         HashMap<Integer,Integer> map = new HashMap<>();
         int countSoFar =0;
         for(int num:uniqueArr){
            map.put(num,countSoFar);
            countSoFar +=freqMap.get(num);
         }
         int result[] = new int[nums.length];
         for(int i =0;i<n;i++){
            result[i]= map.get(nums[i]);
         }

 return result;

          
        }
       
        
    }
