class Solution {
    //Approach (2 pointers)
    //T.C : O(n)
    //S.C : O(1)
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        //first let's explore case with existing AP's scenarios.
        int len = 2; //because always 2 length Ap is possible.
        int result = 3; // we can form atleast of 3 length, as //4 <= nums.length <= 10^5

        for(int i=2;i<n;i++){
            if(nums[i] - nums[i-1] == nums[i-1] - nums[i-2]){
                len++;
            }else{
                //reset
                len = 2;
            }
            result = Math.max(result, Math.min(len+1,n));
        }

        //Now merge scenarios, check copy for d finding.
        for(int i=1;i<n-1;i++){
            int gap = nums[i+1] - nums[i-1];
            if(gap%2 != 0){
                //not possible, even after replacing, since no replacing value can satisfy.
                continue;
            }

            int d = gap/2;
            if (nums[i] - nums[i - 1] == d){
                continue;
            }
            int left = 1, right = 1;
            //now we merged, now go left and right for max. length subarray AP with that d.
            for(int j=i-1;j>=1 && nums[j] - nums[j-1] == d;j--){
                left++;
            }

            for(int j=i+1;j<n-1 && nums[j+1] - nums[j] == d;j++){
                right++;
            }
            result = Math.max(result, left+1+right);
        }
        return result;
    }
}