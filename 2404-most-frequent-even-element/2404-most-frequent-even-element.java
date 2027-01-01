class Solution {
    public int mostFrequentEven(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        // Step 1: Count frequency of even numbers
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            }
        }
        // Step 2: Initialize variables
        int small = Integer.MAX_VALUE;
        int maxFreq = 0;
        // Step 3: Find most frequent even number
        for (Integer key : map.keySet()) {
            int freq = map.get(key);
            if (freq > maxFreq) {
                maxFreq = freq;
                small = key;
            }
            else if (freq == maxFreq) {
                small = Math.min(small, key);
            }
        }
        // Step 4: If no even number exists
        if (maxFreq == 0) {
            return -1;
        }

        return small;
    }
}