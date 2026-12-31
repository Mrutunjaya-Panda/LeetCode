class Solution {
    public int findCenter(int[][] edges) {
        int center = (edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1])
        ? edges[0][0]
        : edges[0][1];

        for (int[] edge : edges) {
            if (edge[0] != center && edge[1] != center) {
                return -1;
            }
        }
        return center;
    }
}
//T.C:- O(N)
//S.C:- O(1)