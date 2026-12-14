
class Solution {
    public int maxLength(int[] arr) {

        int n = arr.length;

        Map<Integer, Integer> map = new HashMap<>();

        int prefixsum = 0;
        int maxLen = 0;

        for (int i = 0; i < n; i++) {

            prefixsum += arr[i];

         
            if (prefixsum == 0) {
                maxLen = i + 1;
            }
            int req = prefixsum-0;

            if (map.containsKey(req)) {

                int len = i - map.get(req);

                maxLen = Math.max(maxLen, len);
            } 
 
                map.putIfAbsent(prefixsum, i);
            
        }

        return maxLen;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna