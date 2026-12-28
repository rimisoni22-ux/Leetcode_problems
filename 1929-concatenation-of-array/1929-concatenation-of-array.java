class Solution {
    public int[] getConcatenation(int[] nums) {

        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(i,nums[i]);
        }

        // make a new array for concatination
        int arr[] = new int[2*n];
        for(int i=0;i<n;i++){
            arr[i] = map.get(i);
            arr[i+n] = map.get(i);
        }
        return arr;

    }
}