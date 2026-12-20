//Approach-1 (Simple Brute Force)
//T.C : O(n^2)
//S.C : O(1)
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum = 0;

        for (int i = 0; i < n; i++) {
            int mn = nums[i];
            int mx = nums[i];

            for (int j = i; j < n; j++) {
                mn = Math.min(mn, nums[j]);
                mx = Math.max(mx, nums[j]);

                sum += mx - mn; // range of subarray [i..j]
            }
        }

        return sum;
    }
}