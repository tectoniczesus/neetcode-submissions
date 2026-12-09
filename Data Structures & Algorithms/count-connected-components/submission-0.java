class Solution {
    public int countComponents(int n, int[][] edges) {
      List<List<Integer>> adj = new ArrayList<>();
      boolean[]visited = new boolean[n];
      for(int i = 0;i<n;i++){
        adj.add(new ArrayList<>());
      }
      for(int[]is:edges){
        adj.get(is[0]).add(is[1]);
        adj.get(is[1]).add(is[0]);
      }

      int count = 0;
      for(int i = 0;i<n;i++){
        if(!visited[i]){
            count++;
            dfs(i,adj,visited);
        }
      }
    return count;
    }
    public void dfs(int i , List<List<Integer>> adj, boolean[]visited){
     visited[i]=true;
     for(int nei: adj.get(i)){
        if(!visited[nei]){
            dfs(nei,adj,visited);
        }
     }
    }
}
