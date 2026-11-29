class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n=board.length;
      for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            if(board[i][j]=='.') continue;
            if(!check(board,i,j)) return false;
        }
      }
      return true;  
    }
    boolean check(char arr[][] ,int i,int j){
        int val=arr[i][j]-'0';
        int row=i;
        int col=0;
        while(col<arr.length){
            if(col!=j &&val==arr[row][col]-'0') return false;
            col++;
        }
        row=0;
        col=j;
        while(row<arr.length){
            if(row!=i &&val==arr[row][col]-'0') return false;
            row++;
        }
        if(i>=3) row=i-(i%3);
        else row=0;
        if(j>=3) col=j-(j%3);
        else col=0;
        for(int k=row;k<row+3;k++){
        for(int p=col;p<col+3;p++){
            if((k!=i || p!=j) && val==arr[k][p]-'0') return false;
        }
        }
        return true;
    }
}