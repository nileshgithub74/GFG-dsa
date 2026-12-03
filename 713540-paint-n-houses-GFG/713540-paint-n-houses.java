class Solution {
  static int[][] dp;
  public static int solve(int n, int prevColor, int[] red, int[] green,
                          int[] blue) {

    if (n == 0) {
      return 0;
    }
    if (dp[n][prevColor] != -1) {
      return dp[n][prevColor];
    }

    int ans = Integer.MAX_VALUE;

    if (prevColor != 0) {
      int r = red[n - 1] + solve(n - 1, 0, red, green, blue);
      ans = Math.min(ans, r);
    }

    if (prevColor != 1) {
      int g = green[n - 1] + solve(n - 1, 1, red, green, blue);
      ans = Math.min(ans, g);
    }

    if (prevColor != 2) {
      int b = blue[n - 1] + solve(n - 1, 2, red, green, blue);
      ans = Math.min(ans, b);
    }

    return dp[n][prevColor] = ans;
  }
  public int distinctColoring(int[] red, int[] green, int[] blue) {
    // code here

    int n = red.length;
    dp = new int[n + 1][4];
    for (int[] x : dp) {
      Arrays.fill(x, -1);
    }

    return solve(n, 3, red, green, blue);
  }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna