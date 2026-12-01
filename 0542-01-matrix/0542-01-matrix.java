class Triplet{
   int row;
   int col;
   int dis;
   Triplet(int row,int col,int dis){
       this.row=row;
       this.col=col;
       this.dis=dis;
   }
}
class Solution {
    public int[][] updateMatrix(int[][] grid) {
     Queue<Triplet> q=new LinkedList<>();
    int n=grid.length;
    int m=grid[0].length;
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
           if(grid[i][j]==0){
            q.add(new Triplet(i,j,0));
               grid[i][j]=-1;
           }
           else{
            grid[i][j]=-2;
           }
        }
    }
    while(q.size()!=0){
    Triplet data=q.remove();
    if(data.row>0 && grid[data.row-1][data.col]==-2){
        grid[data.row-1][data.col]=data.dis+1;
        q.add(new Triplet(data.row-1,data.col,data.dis+1));
    }
    if(data.row<grid.length-1 && grid[data.row+1][data.col]==-2){
        grid[data.row+1][data.col]=data.dis+1;
        q.add(new Triplet(data.row+1,data.col,data.dis+1));
    }
    if(data.col>0 && grid[data.row][data.col-1]==-2){
        grid[data.row][data.col-1]=data.dis+1;
        q.add(new Triplet(data.row,data.col-1,data.dis+1));
    }
    if(data.col<grid[0].length-1 && grid[data.row][data.col+1]==-2){
        grid[data.row][data.col+1]=data.dis+1;
        q.add(new Triplet(data.row,data.col+1,data.dis+1));
    }
     }
    for(int i=0;i<grid.length;i++){
      for(int j=0;j<grid[i].length;j++){
         if(grid[i][j]==-1) grid[i][j]=0;
      }
     }
     return grid;
    }
    }