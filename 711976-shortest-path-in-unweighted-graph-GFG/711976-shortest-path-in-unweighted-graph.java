class Solution {
  public int shortestPath(ArrayList<ArrayList<Integer>> adj, int src,
                          int dest) {
    // code here
    int v = adj.size();
    int[] dist = new int[v + 1];

    Arrays.fill(dist, Integer.MAX_VALUE);

    Queue<int[]> q = new PriorityQueue<>((a,b)-> Integer.compare(a[1], b[1]));
    q.add(new int[] {src, 0});
    dist[src] = 0;

    while (!q.isEmpty()) {

      int[] curr = q.remove();

      int node = curr[0];
      int distance = curr[1];

      if (node == dest) {
        return distance;
      }

      for (int neigh : adj.get(node)) {

        int newdist = distance + 1;

        if (newdist < dist[neigh]) {
          dist[neigh] = newdist;

          q.add(new int[] {neigh, newdist});
        }
      }
    }
    return -1;
  }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna