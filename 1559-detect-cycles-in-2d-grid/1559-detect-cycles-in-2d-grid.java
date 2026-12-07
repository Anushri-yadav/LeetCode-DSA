class pair{
    int row;
    int col;
    int r;
    int c;
    pair(int row,int col,int r,int c){
        this.row=row;
        this.col=col;
        this.r=r;
        this.c=c;
    }
}
class Solution {
    public boolean containsCycle(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
      boolean vis[][]=new boolean[n][m];
      Queue<pair> q=new LinkedList<>(); 
      for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            if(!vis[i][j]){
                q.add(new pair(i,j,-1,-1));
                vis[i][j]=true;
                while(q.size()!=0){
                    pair x=q.remove();
                    if(x.row<n-1 &&grid[x.row+1][x.col]==grid[x.row][x.col]){
                        if(!vis[x.row+1][x.col]){
                      q.add(new pair(x.row+1,x.col,x.row,x.col));
                      vis[x.row+1][x.col]=true; 
                        } 
                        else if(x.row+1!=x.r || x.col!=x.c) return true;
                    }
                    
                    if(x.row>0  &&grid[x.row-1][x.col]==grid[x.row][x.col]){
                        if(!vis[x.row-1][x.col]){
                      q.add(new pair(x.row-1,x.col,x.row,x.col));
                      vis[x.row-1][x.col]=true; 
                        }
                         else if(x.row-1!=x.r || x.col!=x.c) return true; 
                    }
                   
                    if(x.col<m-1 &&grid[x.row][x.col+1]==grid[x.row][x.col]){
                        if(!vis[x.row][x.col+1]){
                      q.add(new pair(x.row,x.col+1,x.row,x.col));
                      vis[x.row][x.col+1]=true; 
                        }
                        else if(x.row!=x.r || x.col+1!=x.c) return true; 
                    }
                    
                    if(x.col>0 &&grid[x.row][x.col-1]==grid[x.row][x.col]){
                        if(!vis[x.row][x.col-1]){
                      q.add(new pair(x.row,x.col-1,x.row,x.col));
                      vis[x.row][x.col-1]=true; 
                        } 
                        else if(x.row!=x.r || x.col-1!=x.c) return true;
                    }
                   
                }
            }
        }
      }
      return false; 
    }
}