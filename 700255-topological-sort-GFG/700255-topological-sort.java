class Solution {
  ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
    // code here
    int v = adj.size();

    int[] indegree = new int[v];

    for (int i = 0; i < v; i++) {
      for (int neigh : adj.get(i)) {
        indegree[neigh]++;
      }
    }

    Queue<Integer> q = new LinkedList<>();

    for (int i = 0; i < v; i++) {
      if (indegree[i] == 0) {
        q.add(i);
      }
    }

    ArrayList<Integer> result = new ArrayList<>();

    while (!q.isEmpty()) {
      int curr = q.remove();
      result.add(curr);

      for (int neigh : adj.get(curr)) {
        indegree[neigh]--;

        if (indegree[neigh] == 0) {
          q.add(neigh);
        }
      }
    }

    return result;
  }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna