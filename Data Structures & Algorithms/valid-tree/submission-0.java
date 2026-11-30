class Solution {
     private int []parent;
  private int find(int x){
    if(parent[x]!=x){
      parent[x] = find(parent[x]);
      
    }
    return parent[x];

  }
  public  boolean validTree(int n, int [][]edges){
    if(edges.length != n-1){
      return false;

    }

    parent = new int[n];
    for (int i = 0; i < n; i++) {
      parent[i]=i;
    }
    
    for (int[] is : edges) {
        int rootU = find(is[0]);
        int rootV = find(is[1]);
        if (rootU==rootV) {
          return false;
        }
        parent[rootU ] = rootV;
        
    }
    return true;

  }
}
