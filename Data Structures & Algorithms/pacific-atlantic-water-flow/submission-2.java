class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        boolean[][] pacfic = reached(heights,true);
        boolean[][] atlantic = reached(heights,false);
        List<List<Integer>> list = new ArrayList<>();
        for(int i = 0; i <heights.length;i++){
            for(int j = 0;j<heights[0].length;j++){
                if(pacfic[i][j] && atlantic[i][j]){
                    List<Integer> l = new ArrayList<>();
                    l.add(i);
                    l.add(j);
                    list.add(l);
                }
            }
        }
        return list;
    }
    public boolean[][] reached(int [][] h, boolean pacific){
        int r = h.length;
        int c = h[0].length;
        boolean[][]seen = new boolean[r][c];
        Queue<int[]> queue = new ArrayDeque<>();
        if(pacific){
            for(int i =0;i<c;i++){
                seen[0][i] = true;
                queue.offer(new int[]{0,i});
            }
            for(int i =0;i<r;i++){
                seen[i][0] = true;
                queue.offer(new int[]{i,0});
            }
        }else{
            for(int i =0;i<c;i++){
                seen[r-1][i] = true;
                queue.offer(new int[]{r-1,i});
            }
            for(int i =0;i<r-1;i++){
                seen[i][c-1] = true;
                queue.offer(new int[]{i,c-1});
            }
        }
   int[][]directions = {
    {1,0},
    {-1,0},
    {0,1},
    {0,-1}
   };
        while(!queue.isEmpty()){
           int []curr = queue.poll();
           for(int[]dir:directions){
            int nr = curr[0] + dir[0],nc = curr[1]+dir[1];
            if(nr>=0 && nc>=0 && nr<r && nc<c && !seen[nr][nc]
            && h[nr][nc]>=h[curr[0]][curr[1]]){
                seen[nr][nc] = true;
                queue.offer(new int[]{nr,nc});
            }
           }
        }
        return seen;
    }
}
