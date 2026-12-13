class Solution {
    public int maxProduct(int[] arr) {
        int n = arr.length;
        int prefix =1;
        int suffix = 1;
        int max = Integer.MIN_VALUE;

        for(int i=0; i < n; i++){

            if(prefix ==0) prefix =1;
            if(suffix ==0 ) suffix  = 1;

             prefix *= arr[i];
             suffix *= arr[n-i-1];
             
             int ans= Math.max(prefix, suffix);
             max = Math.max(max, ans);
             
        }
      return max;   
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna