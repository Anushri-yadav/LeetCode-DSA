class pair implements Comparable<pair>{
    int ver;
    int edge;
    pair(int ver,int edge){
        this.ver=ver;
        this.edge=edge;
    }
    public int compareTo(pair p){
        return this.edge-p.edge;
    }
}
class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n=points.length;
        ArrayList<ArrayList<pair>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i!=j){
                adj.get(i).add(new pair(j,Math.abs(points[i][0]-points[j][0])+Math.abs(points[i][1]-points[j][1])));
                }
            }
        }
        boolean vis[]=new boolean[n];
        PriorityQueue<pair> pq=new PriorityQueue<>();
        int sum=0;
        pq.add(new pair(0,0));
        while(pq.size()!=0){
            pair x=pq.remove();
            if(vis[x.ver]) continue;
            if(check(vis)) break;
            for(pair ele :adj.get(x.ver)){
                if(!vis[ele.ver]) pq.add(new pair(ele.ver,ele.edge));
            }
            if(!vis[x.ver]){
                sum+=x.edge;
                vis[x.ver]=true;
            }
        }
        return sum;
    }
    boolean check(boolean[] arr){
        for(int i=0;i<arr.length;i++){
            if(!arr[i]) return false;
        }
        return true;
    }
}