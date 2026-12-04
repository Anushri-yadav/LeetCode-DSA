class Triplet implements Comparable<Triplet>{
int idx;
int jdx;
int maxeff;
Triplet(int idx,int jdx,int maxeff){
    this.idx=idx;
    this.jdx=jdx;
    this.maxeff=maxeff;
}
public int compareTo(Triplet t){
    return this.maxeff-t.maxeff;
}
}
class Solution {
    public int minimumEffortPath(int[][] heights) {
        int n=heights.length;
        int m=heights[0].length;
        int a[][]=new int[n][m];
      for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            a[i][j]=Integer.MAX_VALUE;
        }
      } 
      a[0][0]=0;
      PriorityQueue<Triplet> pq=new PriorityQueue<>();
      pq.add(new Triplet(0,0,0));
      while(pq.size()!=0){
        Triplet x=pq.remove();
        if(x.idx==n-1 && x.jdx==m-1) return x.maxeff;
        if(x.idx<n-1 &&a[x.idx+1][x.jdx]>Math.max(x.maxeff,Math.abs(heights[x.idx][x.jdx]-heights[x.idx+1][x.jdx]))){
            a[x.idx+1][x.jdx]=Math.max(x.maxeff,Math.abs(heights[x.idx][x.jdx]-heights[x.idx+1][x.jdx]));
            pq.add(new Triplet(x.idx+1,x.jdx,a[x.idx+1][x.jdx]));
        }
         if(x.idx>0 &&a[x.idx-1][x.jdx]>Math.max(x.maxeff,Math.abs(heights[x.idx][x.jdx]-heights[x.idx-1][x.jdx]))){
            a[x.idx-1][x.jdx]=Math.max(x.maxeff,Math.abs(heights[x.idx][x.jdx]-heights[x.idx-1][x.jdx]));
            pq.add(new Triplet(x.idx-1,x.jdx,a[x.idx-1][x.jdx]));
        }
         if(x.jdx<m-1 &&a[x.idx][x.jdx+1]>Math.max(x.maxeff,Math.abs(heights[x.idx][x.jdx]-heights[x.idx][x.jdx+1]))){
            a[x.idx][x.jdx+1]=Math.max(x.maxeff,Math.abs(heights[x.idx][x.jdx]-heights[x.idx][x.jdx+1]));
            pq.add(new Triplet(x.idx,x.jdx+1,a[x.idx][x.jdx+1]));
        }
         if(x.jdx>0 &&a[x.idx][x.jdx-1]>Math.max(x.maxeff,Math.abs(heights[x.idx][x.jdx]-heights[x.idx][x.jdx-1]))){
            a[x.idx][x.jdx-1]=Math.max(x.maxeff,Math.abs(heights[x.idx][x.jdx]-heights[x.idx][x.jdx-1]));
            pq.add(new Triplet(x.idx,x.jdx-1,a[x.idx][x.jdx-1]));
        }
      } 
      return 0;
    }
}