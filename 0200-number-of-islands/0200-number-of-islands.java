class pair{
    int idx;
    int jdx;
    pair(int idx,int jdx){
        this.idx=idx;
        this.jdx=jdx;
    }
}
class Solution {
    public int numIslands(char[][] a) {
        Queue<pair> q=new LinkedList<>();
        boolean[][] arr=new boolean[a.length][a[0].length];
        int count=0;
      for(int i=0;i<a.length;i++){
        for(int j=0;j<a[0].length;j++){
            if(!arr[i][j] &&a[i][j]=='1'){
                count++;
                q.add(new pair(i,j));
                arr[i][j]=true;
                while(q.size()!=0){
                    pair data=q.remove();
                    if(data.idx>0 && !arr[data.idx-1][data.jdx] && a[data.idx][data.jdx]=='1'){
                        q.add(new pair(data.idx-1,data.jdx));
                        arr[data.idx-1][data.jdx]=true;
                    }
                     if(data.idx<a.length-1 && !arr[data.idx+1][data.jdx] && a[data.idx][data.jdx]=='1'){
                        q.add(new pair(data.idx+1,data.jdx));
                        arr[data.idx+1][data.jdx]=true;
                    }
                     if(data.jdx>0 && !arr[data.idx][data.jdx-1] && a[data.idx][data.jdx]=='1'){
                        q.add(new pair(data.idx,data.jdx-1));
                        arr[data.idx][data.jdx-1]=true;
                    }
                     if(data.jdx<a[0].length-1 && !arr[data.idx][data.jdx+1] && a[data.idx][data.jdx]=='1'){
                        q.add(new pair(data.idx,data.jdx+1));
                        arr[data.idx][data.jdx+1]=true;
                    }
                }
            }
        }
      }
        return count;
    }
}