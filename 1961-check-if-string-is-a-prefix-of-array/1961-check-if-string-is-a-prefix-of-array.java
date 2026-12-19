class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int i=0;
        for(String word : words){
            //for this current word check char by char with the string.
            for(int j=0;j<word.length();j++){
                if(i<n && word.charAt(j) == s.charAt(i)){
                    i++;
                }else{
                    //ended early.
                    return false;
                }
                
            }
            if(i == n){
                //we found the prefix s.
                //// The prefix condition is satisfied
                return true;
            }
        }
        // s still has characters left after all words have been traversed
        return false;
    }
}

// Let n be the length of s, and let m be the total length of all strings in words.
// Time complexity: O(min(n,m)).