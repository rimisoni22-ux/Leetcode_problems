
class Solution {
    public String reverseStr(String s, int k) {

        int TotalCharcount = 0;
        int n = s.length();

        for (int i = 0; i < s.length(); i++) {
            TotalCharcount++;
        }

        char[] arr = s.toCharArray();

        if (TotalCharcount < k) {
            reverse(arr, 0, n - 1);
        }
        else if (TotalCharcount < 2 * k && TotalCharcount >= k) {
            reverse(arr, 0, k - 1);
        }
        else {
            for (int i = 0; i < n; i += 2 * k) {
                reverse(arr, i, Math.min(i + k - 1, n - 1));
            }
        }

        return new String(arr);
    }

    public void reverse(char[] arr, int left, int right) {

        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}
