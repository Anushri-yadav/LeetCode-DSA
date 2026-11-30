class Solution {
    public int findCircleNum(int[][] a) {
        Queue<Integer> q=new LinkedList<>();
        boolean[] arr=new boolean[a.length];
        int count=0;
        for(int i=0;i<a.length;i++){
            if(!arr[i]){
                count++;
                q.add(i);
                arr[i]=true;
                while(q.size()!=0){
                    int x=q.remove();
                    for(int k=0;k<a.length;k++){
                        if(a[x][k]==1 &&!arr[k]){
                            q.add(k);
                            arr[k]=true;
                        }
                    }
                }
            }
        }
        return count;
    }
}