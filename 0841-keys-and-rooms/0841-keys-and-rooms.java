class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> room) {
        int n=room.size();
        int[][] a=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<room.get(i).size();j++){
                a[i][room.get(i).get(j)]=1;
            }
        }
        Queue<Integer> q=new LinkedList<>();
        boolean []arr=new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){
           if(!arr[i]){
           count++;
            q.add(i);
            arr[i]=true;
            while(q.size()!=0){
                int x=q.remove();
                for(int k=0;k<n;k++){
                    if(a[x][k]==1 && !arr[k]){
                        q.add(k);
                        arr[k]=true;
                    }
                }
            }
           } 
        } 
        if(count==1) return true;
        return false;
    }
}