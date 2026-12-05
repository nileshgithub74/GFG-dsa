class Solution {
    public ArrayList<Integer> maxMeetings(int[] s, int[] f) {

        int n = s.length;
        int[][] intervals = new int[n][3];

        for (int i = 0; i < n; i++) {
            intervals[i][0] = s[i];
            intervals[i][1] = f[i];
            intervals[i][2] = i + 1;
        }


        Arrays.sort(intervals, (a, b) -> {
            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[2], b[2]);
        });

        ArrayList<Integer> result = new ArrayList<>();

        int lastEnd = -1;

        for (int i = 0; i < n; i++) {

            if (intervals[i][0] > lastEnd) {

                result.add(intervals[i][2]);
                lastEnd = intervals[i][1];
            }
        }

        
        Collections.sort(result);

        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna