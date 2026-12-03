class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {

        int n = customers.length;
        int total = 0;
        int sum = 0;
        int maxSum = 0;

        // Count already satisfied customers
        for (int i = 0; i < n; i++) {
            if (grumpy[i] == 0) {
                total += customers[i];
            }
        }

        // Calculate first window sum
        for (int i = 0; i < minutes; i++) {
            if (grumpy[i] == 1) {
                sum += customers[i];
            }
        }

        maxSum = sum;

        // Slide the window
        for (int i = minutes; i < n; i++) {

            if (grumpy[i - minutes] == 1) {
                sum -= customers[i - minutes];
            }

            if (grumpy[i] == 1) {
                sum += customers[i];
            }

            maxSum = Math.max(maxSum, sum);
        }

        return total + maxSum;
    }
}