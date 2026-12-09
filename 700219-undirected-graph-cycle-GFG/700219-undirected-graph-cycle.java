class Solution {
  public boolean bfs(ArrayList<ArrayList<Integer>> adjlist, boolean[] visited,
                     int src) {

    Queue<int[]> q = new LinkedList<>();
    q.add(new int[] {src, -1});
    visited[src] = true;

    while (!q.isEmpty()) {
      int[] curr = q.remove();

      int node = curr[0];
      int parent = curr[1];

      for (int neigh : adjlist.get(node)) {
        if (neigh == parent) {
          continue;
        } else if (visited[neigh] && neigh != parent) {
          return true;
        } else {
          visited[neigh] = true;
          q.add(new int[] {neigh, node});
        }
      }
    }
    return false;
  }

  public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
    // Code here
    int v = adj.size();
    boolean[] visited = new boolean[v + 1];
    for (int i = 0; i < v; i++) {
      if (!visited[i]) {
          
        if (bfs(adj, visited, i)) {
          return true;
        }
      }
    }
    return false;
  }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna