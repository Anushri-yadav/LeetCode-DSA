class Solution {
    public int[] findOrder(int n, int[][] pre) {
        int[] ans=new int[n];
        int m=0;
   ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
    for(int i=0;i<n;i++){
        adj.add(new ArrayList<>());
    } 
    int a[]=new int[n];
    for(int i=0;i<pre.length;i++){
        adj.get(pre[i][1]).add(pre[i][0]);
        a[pre[i][0]]++;
    }
    Queue<Integer> q=new LinkedList<>();
    int count=0;
    for(int i=0;i<n;i++){
      if(a[i]==0){
          q.add(i);
          count++;
          ans[m]=i;
          m++;
      }
    }
    while(q.size()!=0){
        int x=q.remove();
        for(int ele :adj.get(x)){
           if(a[ele]!=0){
            a[ele]--;
            if(a[ele]==0){
            q.add(ele);
            count++;
            ans[m]=ele;
            m++;
            }
           } 
        }
    }
    if(count==n) return ans;
    return new int[0];
    }
}