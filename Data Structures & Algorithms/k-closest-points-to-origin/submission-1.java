class Solution {
    public int[][] kClosest(int[][] points, int k) {
      PriorityQueue<int[]> queue = new PriorityQueue<>((a,b)->Integer.compare(dist(b),dist(a)));
      for(int[]is: points){
        queue.offer(is);
        if(queue.size()>k){
        queue.poll();
      }
      }
      
      int[][]result = new int[k][2];
      for(int i = 0;i<k;i++){
        result[i] = queue.poll();

      }

      return result;

      
    }

    public int dist(int[]points){
        return points[0]*points[0] + points[1]*points[1];
    }
}
