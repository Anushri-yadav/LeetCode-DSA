class Solution {
    public void solveSudoku(char[][] board) {
        int n=board.length;
       char[][] arr=new char[n][n]; 
        tour(0,0,board,0);
    }
    boolean tour(int i,int j,char[][] arr,int num){
        if(i == arr.length) return true;
        if(j == arr.length) return tour(i+1,0,arr,num+1);
        if(arr[i][j] != '.') return tour(i,j+1,arr,num+1);
       for(int data = 1; data <= 9; data++) {
    if(check(data, arr, i, j)) {
        arr[i][j] = (char)(data + '0');
        if(tour(i,j+1,arr,num+1)) return true;
        arr[i][j] = '.';
    }
}
return false;
    }
     boolean check(int val,char arr[][] ,int i,int j){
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

