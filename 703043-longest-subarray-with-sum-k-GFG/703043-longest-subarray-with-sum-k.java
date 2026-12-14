
class Solution {
    public int longestSubarray(int[] arr, int k) {

        int n = arr.length;

        Map<Long, Integer> map = new HashMap<>();

        long prefixsum = 0;
        int max = 0;

        for (int i = 0; i < n; i++) {

            prefixsum += arr[i];

            if (prefixsum == k) {
                max = i + 1;
            }

            long required = prefixsum - k;

            if (map.containsKey(required)) {

                int len = i - map.get(required);

                max = Math.max(len, max);
            }

            map.putIfAbsent(prefixsum, i);
        }

        return max;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna