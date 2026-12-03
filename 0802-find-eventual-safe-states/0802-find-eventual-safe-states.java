class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
    int a[]=new int[graph.length];
    ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
    for(int i=0;i<graph.length;i++){
       adj.add(new ArrayList<>());
    }
     for(int i=0;i<graph.length;i++){
        for(int j=0;j<graph[i].length;j++){
            adj.get(graph[i][j]).add(i);
            a[i]++;
        }
    }
    int n=adj.size();
    List<Integer> ans=new ArrayList<>();
    Queue<Integer> q=new LinkedList<>();
    for(int i=0;i<n;i++){
       if(a[i]==0){
        q.add(i);
        ans.add(i);
       }
    }
    while(q.size()!=0){
        int x=q.remove();
        for(int ele :adj.get(x)){
           if(a[ele]!=0){
            a[ele]--;
            if(a[ele]==0){
            q.add(ele);
            ans.add(ele);
            }
           } 
        }
    }
    Collections.sort(ans);
     return ans;
    }
}