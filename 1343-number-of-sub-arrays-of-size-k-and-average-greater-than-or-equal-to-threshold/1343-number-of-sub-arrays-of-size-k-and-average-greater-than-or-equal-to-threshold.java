class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n = arr.length;
        int minwinsum = 0;
        int count = 0;
        // Calculate the first window sum
        for (int i = 0; i < k; i++) {
            minwinsum += arr[i];
        }
        if (minwinsum >= threshold * k) {
            count++;
        }
        // Slide the window
        for (int i = k; i < n; i++) {
         minwinsum -= arr[i - k];
            minwinsum += arr[i];
            if (minwinsum >= threshold * k) {
                count++;
            }
        }
        return count;
    }
}



//         while (right < n) {
//            minwinsum += arr[right];
//             if (right - left + 1 == k) {
//                 if (minwinsum >= threshold*k) {
//                     count++;
//                 }

//                 minwinsum -= arr[left];
//                 left++;
//             }

//             right++;
//         }

//         return count;
//     }
// }
