class Solution {
  public int maxSubarraySum(int[] arr, int k) {
    // Code here
    int n = arr.length;

    int left = 0;
    int right = 0;
    int sum = 0;
    int maxSum = Integer.MIN_VALUE;

  

    while (right < n) {

      sum += arr[right];

      int len = right - left + 1;
      if (len == k) {
        maxSum = Math.max(maxSum, sum);

        sum -= arr[left];
        left++;
      }
      right++;
    }

    return maxSum;
  }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna