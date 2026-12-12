class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int maxEle = Integer.MIN_VALUE;
        int secondMaxEle = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            if(Math.abs(nums[i]) > maxEle){
                secondMaxEle = maxEle;
                maxEle = Math.abs(nums[i]);
            }else if(Math.abs(nums[i]) > secondMaxEle){
                secondMaxEle = Math.abs(nums[i]);
            }
        }
        return 1L*maxEle*secondMaxEle*100000L;
    }
}