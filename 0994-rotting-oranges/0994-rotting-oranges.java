class Triplet{
int row;
int col;
int time;
Triplet(int row,int col,int time){
    this.row=row;
    this.col=col;
    this.time=time;
}
}
class Solution {
    public int orangesRotting(int[][] grid) {
       Queue<Triplet> q=new LinkedList<>();
       for(int i=0;i<grid.length;i++){
        for(int j=0;j<grid[i].length;j++){
           if(grid[i][j]==2) q.add(new Triplet(i,j,0));
        }
       }
       int max=0;
       while(q.size()!=0){
        Triplet data=q.remove();
        max=Math.max(max,data.time);
        if(data.row>0 && grid[data.row-1][data.col]==1){
            grid[data.row-1][data.col]=2;
            q.add(new Triplet(data.row-1,data.col,data.time+1));
        }
        if(data.row<grid.length-1 && grid[data.row+1][data.col]==1){
            grid[data.row+1][data.col]=2;
            q.add(new Triplet(data.row+1,data.col,data.time+1));
        }
        if(data.col>0 && grid[data.row][data.col-1]==1){
            grid[data.row][data.col-1]=2;
            q.add(new Triplet(data.row,data.col-1,data.time+1));
        }
        if(data.col<grid[0].length-1 && grid[data.row][data.col+1]==1){
            grid[data.row][data.col+1]=2;
            q.add(new Triplet(data.row,data.col+1,data.time+1));
        }
       }
      for(int i=0;i<grid.length;i++){
        for(int j=0;j<grid[i].length;j++){
           if(grid[i][j]==1) return -1;
        }
       }
       return max;
    }
}