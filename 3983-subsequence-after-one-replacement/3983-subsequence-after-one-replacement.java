class Solution {
    //we will use prefix and suffix logic to find out
    //first freeIndex from left and right.
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] leftFirstFreeIdx = new int[n];
        Arrays.fill(leftFirstFreeIdx,100001);
        int j=0;
        for(int i=0;i<n;i++){
            while(j<m && t.charAt(j) != s.charAt(i)){
                j++;
            }
            //if it doesn't match atall
            if(j == m){
                break;
            }
            //else we got a matching character, assign the nextFreeIdx which could be replaced.
            leftFirstFreeIdx[i] = j+1;
            j++;
        }
        int[] rightFirstFreeIdx = new int[n];
        Arrays.fill(rightFirstFreeIdx,-1);
        j=m-1;
        for(int i=n-1;i>=0;i--){
            while(j>=0 && t.charAt(j) != s.charAt(i)){
                j--;
            }
            //if it doesn't match atall
            if(j < 0){
                break;
            }
            //else we got a matching character, assign the nextFreeIdx which could be replaced.
            rightFirstFreeIdx[i] = j-1;
            j--;
        }

        for(int i=0;i<n;i++){
            int leftFree = (i-1) >=0 ? leftFirstFreeIdx[i-1] : 0;
            int rightFree = (i+1) < n ? rightFirstFreeIdx[i+1] : m-1;
            if(leftFree <= rightFree){
                //means atleast 1 character is present in the middle of t which could be replaced with ith index character to make a valid subsequence.
                return true;
            }
        }
        return false;
    }
}

//Approach (Trying each index as replacement and greedily picking left and right free index)
//T.C : O(m+n)
//S.C : O(n)