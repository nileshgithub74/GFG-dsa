class Solution {
    public int[] simulateArray(int[] arr, int k) {

        int n = arr.length;

        while (k > 0) {

            int[] updated = arr.clone();

            for (int i = 0; i < n; i++) {

                if (i > 0 && arr[i] > arr[i - 1]) {
                    updated[i]++;
                }

                if (i < n - 1 && arr[i] <= arr[i + 1]) {
                    updated[i]--;
                }
            }

            arr = updated;
            k--;
        }

        return arr;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna