class Solution {
    public int maxAreaOfIsland(int[][] grid) {
     int maxArea = 0;
     int row = grid.length;
     int col = grid[0].length;
     for(int i = 0;i<row;i++){
        for(int j = 0 ;j<col;j++){
            if(grid[i][j]==1){
                int area = dfs(i,j,grid);
                maxArea = Math.max(maxArea,area);
            }
        }
     }   
     return maxArea;
    }
    public int dfs(int row, int col, int grid[][]){
        if(row<0||col<0||row>=grid.length||col>=grid[0].length||grid[row][col]==0){
            return 0;
        }
        int area = 1;
        grid[row][col] = 0;
        area += dfs(row+1,col,grid);
        area += dfs(row-1,col,grid);
        area += dfs(row,col+1,grid);
        area += dfs(row,col-1,grid);
        return area;
    }
}
