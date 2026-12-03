class pair implements Comparable<pair> {
    int idx;
    double edx;

    pair(int idx, double edx) {
        this.idx = idx;
        this.edx = edx;
    }

    public int compareTo(pair p) {
        return Double.compare(p.edx, this.edx);
    }
}

class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb,
                                 int start, int end) {

        ArrayList<ArrayList<ArrayList<Double>>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < succProb.length; i++) {

            ArrayList<Double> list1 = new ArrayList<>();
            list1.add((double) edges[i][1]);
            list1.add(succProb[i]);

            adj.get(edges[i][0]).add(list1);

            ArrayList<Double> list2 = new ArrayList<>();
            list2.add((double) edges[i][0]);
            list2.add(succProb[i]);

            adj.get(edges[i][1]).add(list2);
        }

        double[] a = new double[n];

        PriorityQueue<pair> pq = new PriorityQueue<>();

        a[start] = 1.0;
        pq.add(new pair(start, 1.0));

        while (!pq.isEmpty()) {

            pair x = pq.remove();

            if (a[x.idx] > x.edx) continue;

            for (ArrayList<Double> ele : adj.get(x.idx)) {

                int node = ele.get(0).intValue();
                double prob = ele.get(1);

                if (a[node] < prob * x.edx) {

                    a[node] = prob * x.edx;

                    pq.add(new pair(node, a[node]));
                }
            }
        }

        return a[end];
    }
}