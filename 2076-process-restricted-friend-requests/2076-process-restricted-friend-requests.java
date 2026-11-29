class Solution {
    //Approach - (DSU)
    //T.C : O(R × Q × α(n)), where Q = number of requests and R = number of restrictions, α(n) = inverse Ackermann function.
    //S.C : O(n)
    //It is a very nice DSU Concept problem.

    int[] parent;
    int[] rank;

    int find(int x){
        if(x == parent[x]){
            return x;
        }
        return parent[x] = find(parent[x]);
    }

    //now union.
    void union(int x,int y){
        int xParent = parent[x];
        int yParent = parent[y];

        if(rank[xParent] > rank[yParent]){
            //means make xParent as the parent.
            parent[yParent] = xParent;
        }else if(rank[xParent] < rank[yParent]){
            parent[xParent] = yParent;
        }else{
            //make anyone as the parent.
            //parent[xParent] = yParent;
            //rank[yParent]++;
            //OR
            parent[yParent] = xParent;
            rank[xParent]++;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        //traverse over requests.
        boolean[] result = new boolean[requests.length];
        int i=0;
        for(int[] req : requests){
             
            int u = req[0];
            int v = req[1];

            //find top-most parent of each.
            int rootU = find(u);
            int rootV = find(v);

            boolean canBeFriends = true;

            // If they're in different groups
            if(rootU != rootV){
                for(int[] restriction : restrictions){
                    int x = restriction[0];
                    int y = restriction[1];

                    //find top-most parent of these as well
                    int rootX = find(x);
                    int rootY = find(y);

                    //check for the current request, if they comes in 1 group which is restricted.
                    if((rootX == rootU && rootY == rootV) || (rootX == rootV && rootY == rootU)){
                        canBeFriends = false;
                        break;
                    }
                }
            }

            if(canBeFriends){
                //combine them in 1 group.
                union(u,v);
            }
            result[i] = canBeFriends;
            i++;
        }
        return result;
    }
}