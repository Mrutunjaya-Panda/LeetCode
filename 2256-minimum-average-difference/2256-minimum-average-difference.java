class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        //find prefix_sum.
        long[] pre = new long[n];
        long sum=0;
        for(int i=0;i<n;i++){
            sum += nums[i];
            pre[i] = sum;
        }
        
        long ls=0, rs=0;
        long numL=0, numR=0;
        long avgL=0, avgR=0;
        long diff = Long.MAX_VALUE;
        long res = 0;
        for(int i=0;i<n;i++){
            ls = pre[i];
            numL = i+1;
            avgL = ls/numL;

            rs = pre[n-1] - ls;
            numR = n-numL;
            if(numR==0){
                avgR = 0;
            }else{
                avgR = rs/numR;
            }
            if(Math.abs(avgL-avgR) < diff){
                diff = Math.abs(avgL-avgR);
                res = i;
            }
            //res = Math.min(res,diff);
        }
        return (int)res;
    }
}