class Solution {
  public boolean bfs(ArrayList<ArrayList<Integer>> adjlist, boolean[] visited,
                     int src , int parent) {
                visited[src] = true;
                
    for(int neigh : adjlist.get(src)){
        
        if(neigh == parent){
            continue;
        }else if(visited[neigh]  && neigh != parent){
            return true;
        }else {
            if(bfs(adjlist, visited, neigh, src)){
                return true;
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
          
        if (bfs(adj, visited, i,-1)) {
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