class Solution {
    //Approach-1 (Using DFS)
    //T.C : O(m*n)
    //S.C : O(1) AUxiliary space and O(m*n) system stack space because of recursion
    //it is a normal dfs question.
    int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};
    List<int[]> result;
    int m;
    int n;
    public void dfs(int[][] land,int i,int j,int[] r2, int[] c2){
        //first mark the currnt cell as visited by making it 0.
        land[i][j] = 0;

        r2[0] = Math.max(r2[0],i);
        c2[0] = Math.max(c2[0],j);
        //now for 4 diff. directions.
        for(int[] dir : directions){
            int i_ = i + dir[0];
            int j_ = j+ dir[1];

            //boundary checks & forest land.
            if(i_ >= 0 && i_ < m && j_ >= 0 && j_ < n && land[i_][j_] == 1){
                dfs(land,i_,j_,r2,c2);
            }
        }
    }
    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;

        result = new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                //we only need to take care of groups which are forest.
                if(land[i][j] == 1){
                    //we need top left coordinates as start.
                    int r1 = i;
                    int c1 = j;

                    //bottom-right coordinates, initially set them as -1.
                    //we are using an array, because in java everything is pass by value
                    //and to incorporate pass by reference feature we are doing this.
                    int[] r2 = {-1};
                    int[] c2 = {-1};

                    //now dfs
                    dfs(land,i,j,r2,c2);

                    result.add(new int[]{r1,c1,r2[0],c2[0]});
                }
            }
        }
        int size = result.size();
        int[][] res = new int[size][4];

        for(int i=0;i<size;i++){
            res[i] = result.get(i);
        }
        return res;
    }
}