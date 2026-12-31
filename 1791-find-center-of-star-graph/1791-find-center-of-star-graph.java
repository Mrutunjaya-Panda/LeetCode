class Solution {
    //via indegree approach.
    public int findCenter(int[][] edges) {
        int n = edges.length;
        Map<Integer,Integer> degree = new HashMap<>(); // vertex & its indegree.
        for(int[] edge: edges){
            int v1 = edge[0];
            int v2 = edge[1];
            degree.put(v1, degree.getOrDefault(v1,0)+1);
            degree.put(v2, degree.getOrDefault(v2,0)+1);
        }

        for(var elem : degree.entrySet()){
            if(elem.getValue() == n){
                return elem.getKey();
            }
        }

        return -1;

    }
}

//T.C:- O(N)
//S.C:- O(N)