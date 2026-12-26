class Solution {
    public int flipLights(int n, int presses) {
        //n can only be 1,2, or 3 i.e no. of bulbs, since we have the pattern.
        n = Math.min(n,3);
        
        if(presses == 0){
            //no matter how many bulbs are, only 1 pattern can be formed.
            return 1;
        }
        if(presses == 1){
            //we can hardcode directly since possibilities are very less.
            int[] arr = {2,3,4}; //for n=1,2,3.
            return arr[n-1];
        }
        if(presses == 2){
            //we can hardcode directly since possibilities are very less.
            int[] arr = {2,4,7}; //for n=1,2,3.
            return arr[n-1];
        }

        int[] arr = {2,4,8};
        //for presses >= 3, maximum can be 8.
        return arr[n-1];
    }
}