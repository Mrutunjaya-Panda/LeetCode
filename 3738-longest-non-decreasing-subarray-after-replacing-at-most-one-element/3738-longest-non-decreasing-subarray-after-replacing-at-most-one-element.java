class Solution {
    //Approach (2 pointers)
    //T.C : O(n)
    //S.C : O(1)
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int prevSubarrayLen = 0;
        int i = 0;

        int result = 1;

        while(i < n){
            int j=i;
            while(j+1 < n && nums[j] <= nums[j+1]){
                j++;
            }
            //store the curr len.
            int len = j-i+1;

            //now dipp occured
            //two cases.

            //we can inc. the length of this subarray by 1 surely.
            // Case 1: Increase by +1
            result = Math.max(result, Math.min(len + 1, n));

            //case 2: Merging
            
            if(i>=2){
                //a) merging by replacing i-1
                boolean leftMerge = (nums[i-2] <= nums[i]);
                boolean rightMerge = (i+1 < n && nums[i-1] <= nums[i+1]);

                if(leftMerge || rightMerge){
                    result = Math.max(result, prevSubarrayLen + len);
                }
            }

            //now before next inc. subarray starts.
            i = j+1;
            prevSubarrayLen = len;
        }

        return result;
    }
}