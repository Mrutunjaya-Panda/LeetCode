class Solution {
    //just ask each char, about its contribution in all substrings it was present.
    //using that char as the start point in all substrings.
    //using that char as the end point in all substrings.
    public long appealSum(String s) {
        int n = s.length();
        int[] lastAppearance = new int[26];
        Arrays.fill(lastAppearance, -1);
        long res = 0;
        for(int i=0;i<n;i++){
            int currChar = s.charAt(i);
            //find index in lastAppearance.
            int currIdx = currChar - 'a';
            int lastIdx = lastAppearance[currIdx];

            res += (lastIdx == -1) ? (long)(i+1)*(n-i) : (long)(i - lastIdx)*(n-i);

            lastAppearance[currIdx] = i;
        }
        return res;
    }
}
//t.c:- o(N)