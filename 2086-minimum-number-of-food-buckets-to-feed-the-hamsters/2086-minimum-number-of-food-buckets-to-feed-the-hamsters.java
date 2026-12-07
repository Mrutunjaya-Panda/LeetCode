class Solution {
    //we will follow a greedy approach, since constraints are too high.
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int cnt = 0;
        for(int i=0;i<n;){
            //check if curr pos is hamster
            if(hamsters.charAt(i) == 'H'){
                if(i+1 < n && hamsters.charAt(i+1) == '.'){
                    //then we will place it on the right, since it may happen another hamster 
                    //may be sitted just aside.
                    i += 3;
                    cnt += 1;
                }else if(i-1 >= 0 && hamsters.charAt(i-1) == '.'){
                    cnt += 1;
                    i += 1;
                }else{
                    //it is impossible to feed all.
                    return -1;
                }
            }else{
                //just proceed to find where the next hamster is.
                i++;
            }
        }
        return cnt;
    }
}
//T.C:- O(n)