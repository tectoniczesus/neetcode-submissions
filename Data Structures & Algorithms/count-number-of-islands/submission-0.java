class Solution {
    public int numIslands(char[][] grid) {
        int islandCounter = 0;
        int row = grid.length;
        int col = grid[0].length;
        for(int i = 0;i<row;i++){
            for(int j = 0;j<col;j++){
                if(grid[i][j] == '1'){
                    islandCounter++;
                    DFS(i,j,grid);
                }

            }
        }
        return islandCounter;
    }

    void DFS(int row, int col, char[][]grid){
        if(row<0||col<0||row>grid.length-1||col>grid[0].length-1||grid[row][col]=='0'){
            return;
        }

        grid[row][col] = '0';
        DFS(row-1,col,grid);
        DFS(row+1,col,grid);
        DFS(row,col-1,grid);
        DFS(row,col+1,grid);
    }
}
