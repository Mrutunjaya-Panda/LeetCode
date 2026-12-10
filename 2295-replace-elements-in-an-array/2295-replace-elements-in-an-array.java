class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        // <Element,Index> in nums.
        Map<Integer,Integer> mp = new HashMap<>();
        for(int i=0;i<n;i++){
            mp.put(nums[i],i);
        }

        //now traversing in operations array.
        int m = operations.length;
        for(int i=0;i<m;i++){
            int x = operations[i][0];
            int y = operations[i][1];

            //now replace x in nums with y.
            int index = mp.get(x);
            nums[index] = y;

            mp.remove(x);

            mp.put(y,index);
        }
        return nums;
    }
}
//T.c:- O(n+m)
//S.C:- O(n)