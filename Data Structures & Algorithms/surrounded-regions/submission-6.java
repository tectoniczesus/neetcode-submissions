class Solution {
    public void solve(char[][] board) {
         int row = board.length;
    int col = board[0].length;
    for (int i = 0; i < col; i++) {
      dfs(0, i, board);
      dfs(row-1, i, board);
      
    }
     for (int i = 0; i < row; i++) {
      dfs(i, 0, board);
      dfs(i, col-1, board);
      
    }
    for (int i = 0; i < row; i++) {
      for (int j = 0; j < col; j++) {
        if(board[i][j]=='O'){
          board[i][j]='X';
        }
        if(board[i][j]=='S'){
          board[i][j]='O';
        }
      }
    }

   
    }
    public   char[][] dfs(int i,int j, char[][]board){
    if(i<0 || j<0 || i>=board.length || j>=board[0].length||board[i][j]!='O'){
      return null;
    }
    
     board[i][j] = 'S';

     dfs(i+1, j, board);
     dfs(i-1, j, board);
     dfs(i, j+1, board);
     dfs(i, j-1, board);
     

      return board;
  }
}
