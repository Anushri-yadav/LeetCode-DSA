class pair{
    int row;
    int col;
    pair(int row,int col){
        this.row=row;
        this.col=col;
    }
}
class Solution {
    public int numEnclaves(int[][] grid) {
     int n=grid.length;
        int m=grid[0].length;
        Queue<pair> q=new LinkedList<>();
        for(int i=0;i<n;i++){
         for(int j=0;j<m;j++){
            if(grid[i][j]==1 && ((i==0 || i+1==n) || (j==0 || j+1==m))){
            grid[i][j]=-1;
            q.add(new pair(i,j));
            }    
         }
        }
        while(q.size()!=0){
            pair data=q.remove();
            if(data.row>0 && grid[data.row-1][data.col]==1){
                grid[data.row-1][data.col]=-1;
                q.add(new pair(data.row-1,data.col));
            }
            if(data.row<n-1 && grid[data.row+1][data.col]==1){
                grid[data.row+1][data.col]=-1;
                q.add(new pair(data.row+1,data.col));
            }
            if(data.col>0 && grid[data.row][data.col-1]==1){
                grid[data.row][data.col-1]=-1;
                q.add(new pair(data.row,data.col-1));
            }
            if(data.col<m-1 && grid[data.row][data.col+1]==1){
                grid[data.row][data.col+1]=-1;
                q.add(new pair(data.row,data.col+1));
            }
        }
        int count=0;
        for(int i=0;i<n;i++){
         for(int j=0;j<m;j++){
            if(grid[i][j]==1) count++;
         }
        }
        return count;
    }
};