class Triplet{
    int ver;
    int price;
    int kk;
    Triplet(int ver,int price,int kk){
        this.ver=ver;
        this.price=price;
        this.kk=kk;
    }
}
class pair{
    int ver;
    int price;
    pair(int ver,int price){
        this.ver=ver;
        this.price=price;
    }
}
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<pair>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<flights.length;i++){
            adj.get(flights[i][0]).add(new pair(flights[i][1],flights[i][2]));
        }
        int a[]=new int[n];
        Arrays.fill(a,Integer.MAX_VALUE);
        Queue<Triplet> q=new LinkedList<>();
        q.add(new Triplet(src,0,k));
        while(q.size()!=0){
            Triplet x=q.remove();
            for(pair ele :adj.get(x.ver)){
            if(x.kk>=0 && a[ele.ver]>x.price+ele.price){
              a[ele.ver]=x.price+ele.price; 
              q.add(new Triplet(ele.ver,a[ele.ver],x.kk-1)); 
            }
            }  
        }
        if(a[dst]==Integer.MAX_VALUE) return -1;
        return a[dst];
    }
}