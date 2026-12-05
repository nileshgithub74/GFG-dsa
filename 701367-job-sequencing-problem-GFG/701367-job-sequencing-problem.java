class Solution {
  public ArrayList<Integer> jobSequencing(int[] deadline, int[] profit) {
    // code here
    int n = profit.length;
    int[][] job = new int[n][2];
    int maxDeadline = 0;

    for (int i = 0; i < n; i++) {
      job[i][0] = deadline[i];
      job[i][1] = profit[i];

      maxDeadline = Math.max(maxDeadline, deadline[i]);
    }

    int[] time = new int[maxDeadline + 1];
    Arrays.fill(time, -1);

    Arrays.sort(job, (a, b) -> Integer.compare(b[1], a[1]));

    int count = 0;
    int maxProfit = 0;

    for (int[] x : job) {
      int d = x[0];
      int p = x[1];

      for (int j = d; j >= 1; j--) {
        if (time[j] == -1) {
          time[j] = p;
          count++;
          maxProfit += p;

          break;
        }
      }
    }
    ArrayList<Integer> ans = new ArrayList<>();
    ans.add(count);
    ans.add(maxProfit);

    return ans;
  }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna