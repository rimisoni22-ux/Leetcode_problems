
import java.util.*;

class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {

        int n = nums.length;

        // Step 1: Store frequency of every number in TreeMap
        // TreeMap automatically sorts keys in ascending order
        TreeMap<Integer, Integer> freqMap = new TreeMap<>();

        for (int num : nums) {

            // If number exists, increase its frequency by 1
            // Otherwise, start its frequency from 0 + 1
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        // Step 2: Create another HashMap
        // Key = Number
        // Value = Count of numbers smaller than that number
        HashMap<Integer, Integer> map = new HashMap<>();

        // Tracks total frequency of previously processed numbers
        int countSofar = 0;

        // Step 3: Traverse TreeMap in sorted order
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {

            // Get the current number (key)
            int number = entry.getKey();

            // Get how many times the current number occurs (value)
            int frequency = entry.getValue();

            // Store how many elements are smaller than current number
            map.put(number, countSofar);

            // Add current number's frequency
            // These occurrences will be smaller than the next number
            countSofar += frequency;
        }

        // Step 4: Create result array
        int[] result = new int[n];

        // Step 5: Retrieve the smaller count for each original number
        for (int i = 0; i < n; i++) {

            // Find the answer for nums[i] using HashMap
            result[i] = map.get(nums[i]);
        }

        // Return the final result
        return result;
    }
}
