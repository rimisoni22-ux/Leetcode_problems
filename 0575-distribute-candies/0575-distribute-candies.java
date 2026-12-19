class Solution {
    public int distributeCandies(int[] candyType) {

        Arrays.sort(candyType);

        int count = 1;
        int n = candyType.length;

        for (int i = 1; i < n; i++) {
            if (candyType[i] != candyType[i - 1]) {
                count++;
            }
        }

        return Math.min(count, n / 2);
    }
}
