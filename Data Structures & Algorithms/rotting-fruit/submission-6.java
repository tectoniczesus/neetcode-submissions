class Solution {
    public int orangesRotting(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int fresh = 0;
        Queue<int[]> queue = new LinkedList<>();
        for(int i = 0;i<row;i++){
            for(int j = 0;j<col;j++){
                if(grid[i][j]==2){
                    queue.offer(new int[]{i,j});
                }else if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        if(fresh==0) return 0;
        //all the fresh and rotten find out done
        int [][]directions = {
            {1,0},
            {-1,0},
            {0,1},
            {0,-1}
        };
        int minutes = 0;
        while(!queue.isEmpty() && fresh>0){
            int size = queue.size();
            for(int i = 0;i<size;i++){
               int[]current = queue.poll();
               
                int r = current[0];
                int c = current[1];
                for(int[]dir: directions){
                    int nr = r + dir[0];
                    int nc = c + dir[1];
                    if(nr>=0 && nc>=0 && nr<row && nc<col && grid[nr][nc]==1){
                        grid[nr][nc] = 2;
                        fresh--;
                        queue.offer(new int[]{nr,nc});
                    }
                }
               
            }
            minutes++;
        }
        return fresh==0? minutes: -1;
    }
}
