class pair{
    int row;
    int col;
    pair(int row,int col){
        this.row=row;
        this.col=col;
    }
}
class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        boolean vis[][]=new boolean[n][m];
       Queue<pair> q=new LinkedList<>(); 
       int max=0;
       for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            if(grid[i][j]==1 && !vis[i][j]){
                q.add(new pair(i,j));
                vis[i][j]=true;
                int count=1;
                while(q.size()!=0){
                    pair x=q.remove();
                    if(x.row>0 && !vis[x.row-1][x.col] &&grid[x.row-1][x.col]==1){
                       vis[x.row-1][x.col]=true;
                        q.add(new pair(x.row-1,x.col));
                        count++;
                    }
                    if(x.col>0 && !vis[x.row][x.col-1] &&grid[x.row][x.col-1]==1){
                       vis[x.row][x.col-1]=true;
                        q.add(new pair(x.row,x.col-1));
                        count++;
                    }
                    if(x.row<n-1 && !vis[x.row+1][x.col] &&grid[x.row+1][x.col]==1){
                       vis[x.row+1][x.col]=true;
                        q.add(new pair(x.row+1,x.col));
                        count++;
                    }
                    if(x.col<m-1 && !vis[x.row][x.col+1] &&grid[x.row][x.col+1]==1){
                       vis[x.row][x.col+1]=true;
                        q.add(new pair(x.row,x.col+1));
                        count++;
                    }
                    max=Math.max(max,count);
                }
            }
        }
       }
       return max;
    }
}