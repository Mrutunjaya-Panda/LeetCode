class Solution {
    //Approach (Store the height info of pyramids in each cell and use it to calculate)
    //T.C : O(m*n)
    //S.C : O(m*n)
    public int cntInvertedPyramids(int[][] original){
        int m = original.length;
        int n = original[0].length;

        int[][] grid = new int[m][];
        for (int i = 0; i < m; i++) {
            grid[i] = original[i].clone();
        }

        int result = 0;
        //row 0 can't form pyramid.
        for(int i=1;i<m;i++){
            //0 col and last col elem can't be an apex of a pyramid.
            for(int j=1;j<n-1;j++){
                if(grid[i][j] == 1 && grid[i-1][j] >= 1){
                    //calculate the height for this apex.
                    grid[i][j] = Math.min(grid[i-1][j-1], grid[i-1][j+1]) + 1;
                    //in result cnt will be height-1 for each apex.
                    result += grid[i][j] - 1;
                }
            }
        }
        return result;
    }
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int result = cntInvertedPyramids(grid);

        //reverse pyramid, for cnting normal pyramid cnts.
        //flip up-side-down.
        int[][] reversed = new int[m][];
        for(int i=0;i<m;i++){
            reversed[i] = grid[m-i-1];
        }
        result += cntInvertedPyramids(reversed);
        return result;
    }
}