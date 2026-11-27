class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int row = 0;row<9;row++){
            for(int col = 0;col<9;col++){
                if(board[row][col]=='.') continue;

                if(!isValidRow(board,row,col)){
                    return false;
                }
                if(!isValidCol(board,row,col)){
                    return false;
                }
                if(!isValidBox(board,row,col)){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean isValidRow(char[][]board, int row, int col){
     char num = board[row][col];
     for(int c = 0;c<9;c++){
        if(c!=col && board[row][c]==num){
            return false;
        }
     }
     return true;
    }
    public boolean isValidCol(char[][]board, int row, int col){
    char num = board[row][col];
    for(int r = 0;r<9;r++){
        if(r!=row && board[r][col]==num){
            return false;
        }
    }
    return true;
    }
    public boolean isValidBox(char[][]board, int row, int col){
     char num = board[row][col];
     int startRow = (row/3)*3;
     int startCol = (col/3) *3;
     for(int r = startRow; r< startRow+3;r++){
        for(int c = startCol; c<startCol+3;c++){
            if(r==row && c==col){
                continue;
            }
            if(board[r][c]==num){
                return false;
            }
        }
     }
     return true;
    }
}
