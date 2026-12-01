class Solution {
    public boolean isBipartite(int[][] graph) {
      HashMap<Integer,Character> map=new HashMap<>();
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<graph.length;i++){
        for(int j=0;j<graph[i].length;j++){
        if(!map.containsKey(graph[i][j])){
        q.add(graph[i][j]);
        map.put(graph[i][j],'R');
        while(q.size()!=0){
            int data=q.remove();
            for(int ele : graph[data]){
            char ch=map.get(data);
                if(!map.containsKey(ele)){
                    q.add(ele);
                   if(ch=='R') map.put(ele,'G');
                   else map.put(ele,'R');
                }
                else if(map.get(ele)==ch) return false;
            }
        }
        }
        }
        }
        return true;
    }
}