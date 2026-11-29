class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
         List<List<Integer>> adj = new ArrayList<>();
    for (int i = 0; i < numCourses; i++) {
      adj.add(new ArrayList<>());
    }
    System.out.println(adj);

    int[]indegree = new int[numCourses];
    for (int[] i : prerequisites) {
       int course = i[0];
       int preq = i[1];
      adj.get(preq).add(course);
      indegree[course]++;
    }
    Queue<Integer> queue = new ArrayDeque<>();
    for (int i = 0; i < numCourses; i++) {
      if(indegree[i]==0){
        queue.offer(i);
      }
    }
   int[]topo = new int[numCourses];
   int i = 0;
   int cnt = 0;
   while(!queue.isEmpty()){
    int node = queue.poll();
    
    topo[i++] = node;
    cnt++;
    for (int j : adj.get(node)) {
       indegree[j]--;
       if(indegree[j]==0){
        queue.add(j);
       }
    }
   }
   int[] emptyArray = {};
   if(cnt==numCourses){
    return topo;
   }else{
    return emptyArray;
   }
   
    }
}
