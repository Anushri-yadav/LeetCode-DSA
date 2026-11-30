class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> room) {
        int n=room.size();
        Queue<Integer> q=new LinkedList<>();
        boolean []arr=new boolean[n];
            q.add(0);
            arr[0]=true;
            while(q.size()!=0){
                int x=q.remove();
                for(int k=0;k<room.get(x).size();k++){
                    if(!arr[room.get(x).get(k)]){
                        q.add(room.get(x).get(k));
                        arr[room.get(x).get(k)]=true;
                    }
                }
            } 
            for(int i=0;i<n;i++){
                if(!arr[i]) return false;
            }
         return true;
    }
}