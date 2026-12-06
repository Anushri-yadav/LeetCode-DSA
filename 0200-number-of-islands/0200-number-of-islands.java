class Solution {
        void dfs(int i,int j,char[][]a){
            if(i<0 ||i>a.length-1 ||j<0 || j>a[0].length-1) return;
            if(a[i][j]=='0') return;
            a[i][j]='0';
            dfs(i-1,j,a);
            dfs(i+1,j,a);
            dfs(i,j-1,a);
            dfs(i,j+1,a);
        }
    public int numIslands(char[][] a) {
        int count=0;
      for(int i=0;i<a.length;i++){
        for(int j=0;j<a[0].length;j++){
            if(a[i][j]=='1'){
                count++;
                dfs(i,j,a);
            }
        }
      }
        return count;
    }
}