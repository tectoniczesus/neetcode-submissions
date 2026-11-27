class Solution {
    public boolean exist(char[][] board, String word) {
        //base case1 = index == word.len
        //base. case2 = if i,j,and char does not match with word
        //marking an already visited char,
        //backtracking
        int row = board.length;
        int col = board[0].length;
        for(int i = 0;i<row;i++){
            for(int j = 0;j<col;j++){
                if(backtracking(board,i,j,word,0)) return true;
            }
        }
     return false;
        
    }

    public boolean backtracking(char[][]board, int i,int j, String word, int index){
      //case 1
      if(index == word.length()) return true;

      //case2
      if(i<0||j<0||i>=board.length||j>=board[0].length||board[i][j]!=word.charAt(index)) return false;

      //marking visited
      char temp = board[i][j];
      board[i][j] = '#';

      boolean found = backtracking(board,i+1,j,word,index+1)||
      backtracking(board,i-1,j,word,index+1)||
      backtracking(board,i,j+1,word,index+1)||
      backtracking(board,i,j-1,word,index+1);
      board[i][j] = temp;
      return found;

    


    }
}
