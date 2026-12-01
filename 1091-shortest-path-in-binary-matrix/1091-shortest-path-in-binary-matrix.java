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
    public int shortestPathBinaryMatrix(int[][] grid) {
       int n=grid.length;
       int m=grid[0].length;
       if(grid[0][0]!=0 || grid[n-1][m-1]!=0) return -1;
       if(n==1 && m==1) return 1;
       Queue<Triplet> q=new LinkedList<>(); 
       q.add(new Triplet(0,0,1));
       while(q.size()!=0){
        Triplet data=q.remove();
        if(data.row>0 && grid[data.row-1][data.col]==0){
        grid[data.row-1][data.col]=data.dis+1;
        q.add(new Triplet(data.row-1,data.col,data.dis+1));
    }
    if(data.row<grid.length-1 && grid[data.row+1][data.col]==0){
        grid[data.row+1][data.col]=data.dis+1;
        q.add(new Triplet(data.row+1,data.col,data.dis+1));
    }
    if(data.col>0 && grid[data.row][data.col-1]==0){
        grid[data.row][data.col-1]=data.dis+1;
        q.add(new Triplet(data.row,data.col-1,data.dis+1));
    }
    if(data.col<grid[0].length-1 && grid[data.row][data.col+1]==0){
        grid[data.row][data.col+1]=data.dis+1;
        q.add(new Triplet(data.row,data.col+1,data.dis+1));
    }
    if(data.row>0 && data.col>0 && grid[data.row-1][data.col-1]==0){
        grid[data.row-1][data.col-1]=data.dis+1;
        q.add(new Triplet(data.row-1,data.col-1,data.dis+1));
    }
    if(data.col<grid.length-1 && data.row>0 && grid[data.row-1][data.col+1]==0){
        grid[data.row-1][data.col+1]=data.dis+1;
        q.add(new Triplet(data.row-1,data.col+1,data.dis+1));
    }
    if(data.col>0 && data.row<grid.length-1 && grid[data.row+1][data.col-1]==0){
        grid[data.row+1][data.col-1]=data.dis+1;
        q.add(new Triplet(data.row+1,data.col-1,data.dis+1));
    }
    if(data.col<grid[0].length-1 && data.row<grid.length-1 && grid[data.row+1][data.col+1]==0){
        grid[data.row+1][data.col+1]=data.dis+1;
        q.add(new Triplet(data.row+1,data.col+1,data.dis+1));
    }
       }
       if(grid[n-1][m-1]==0) return -1;
       return grid[n-1][m-1];
    }
}