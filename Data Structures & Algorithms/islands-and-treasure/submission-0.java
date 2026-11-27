class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int [][]directions = {
            {1,0},
            {-1,0},
            {0,1},
            {0,-1}
        };
        int row = grid.length;
        int col = grid[0].length;
        Queue<int[]> queue= new LinkedList<>();
        for(int i = 0;i<row;i++){
            for(int j = 0;j<col;j++){
                if(grid[i][j]==0){
                      queue.add(new int[]{i,j});
                }
            }
        }

        while(!queue.isEmpty()){
            int []current = queue.poll();
            int r = current[0];
            int c = current[1];
            for(int[]dir:directions){
                int nr = r+dir[0];
                int nc = c+ dir[1];

                if(nr<0||nc<0||nr>=row||nc>=col|| grid[nr][nc]!=Integer.MAX_VALUE){
                    continue;
                }

                grid[nr][nc] = grid[r][c] + 1;

                queue.add(new int[]{nr,nc});
            }
        }
    }
}
