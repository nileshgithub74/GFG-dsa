class Solution {
  static int[] dp;
  public int solve(int n, int k) {
    if (n == 1) {
      return k;
    }
    if (n == 2) {
      return k * k;
    }
    if (dp[n] != -1) {
      return dp[n];
    }

    int same = solve(n - 2, k) * (k - 1);
    int diff = solve(n - 1, k) * (k - 1);

    return dp[n] = (same + diff);
  }
  public int countWays(int n, int k) {
    // code here.
    dp = new int[n + 1];
    Arrays.fill(dp, -1);
    return solve(n, k);
  }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna