class Solution {

  static int[][] dp;

  static int matrixMultiplication(int arr[]) {

    int n = arr.length;

    dp = new int[n][n];

    for (int i = 0; i < n; i++) {
      Arrays.fill(dp[i], -1);
    }

    int i = 1;
    int j = n - 1;

    return solve(arr, i, j);
  }

  static int solve(int[] arr, int i, int j) {

    // Base case
    if (i >= j) {
      return 0;
    }

  
    if (dp[i][j] != -1) {
      return dp[i][j];
    }

    int min = Integer.MAX_VALUE;

    for (int k = i; k < j; k++) {

      int left = solve(arr, i, k);
      int right = solve(arr, k + 1, j);

      int cost = arr[i - 1] * arr[k] * arr[j];

      int total = left + right + cost;

      min = Math.min(min, total);
    }

    return dp[i][j] = min;
  }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna