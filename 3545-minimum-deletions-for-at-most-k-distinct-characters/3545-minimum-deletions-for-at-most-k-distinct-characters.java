class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        //cnt the frequency of each char.
        int[] freq = new int[26];
        char[] ch = s.toCharArray();
        for(int i=0;i<n;i++){
            char curr = ch[i];
            freq[curr-'a']++;
        }

        //now sort the freq. array, since only we need the cnt of deletions required.
        Arrays.sort(freq);

        // Keep the last k most frequent characters, delete all the rest
         int deletions = 0;
        for(int i=0;i<26-k;i++){
            deletions += freq[i];
        }

        return deletions;
    }
}