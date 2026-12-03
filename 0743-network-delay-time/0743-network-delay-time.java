class pair implements Comparable<pair>{
    int idx;
    int edge;
    pair(int idx,int edge){
        this.idx=idx;
        this.edge=edge;
    }
    public int compareTo(pair p){
        return this.edge-p.edge;
    }
}
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
      ArrayList<ArrayList<ArrayList<Integer>>> adj=new ArrayList<>();
      for(int i=0;i<n+1;i++){
        adj.add(new ArrayList<>());
      } 
      for(int i=0;i<times.length;i++){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(times[i][1]);
        list.add(times[i][2]);
        adj.get(times[i][0]).add(list);
      }
      
      int[] a=new int[n+1];
      Arrays.fill(a,Integer.MAX_VALUE);
      a[k]=0;
      PriorityQueue<pair> pq=new PriorityQueue<>();
      pq.add(new pair(k,0));
      while(pq.size()!=0){
        pair x=pq.remove();
        if(a[x.idx]<x.edge) continue;
        for(ArrayList<Integer> ele:adj.get(x.idx)){
            if(a[ele.get(0)]>ele.get(1)+x.edge){
                a[ele.get(0)]=ele.get(1)+x.edge;
                pq.add(new pair(ele.get(0),a[ele.get(0)]));
            } 
        }
      }
      int max=Integer.MIN_VALUE;
      for(int i=1;i<n+1;i++){
        if(i!=k &&a[i]==Integer.MAX_VALUE) return -1;
        max=Math.max(max,a[i]);
      }
      return max;
    }
}