class Solution {
    //we can use a stack here but why to use a extra space when we can d the same thing using
    //string.
    public String resultingString(String s) {

        StringBuilder sb = new StringBuilder();
        for(char ch : s.toCharArray()){
            if(sb.length() > 0){
                int curr = ch - 'a';
                int back = sb.charAt(sb.length() -1) - 'a';
                int diff = Math.abs(curr-back);
                if(diff == 1 || diff == 25){
                    //pop or remove
                    sb.deleteCharAt(sb.length() -1);
                    continue;
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}
//Approach (Using string or a stack)
//T.C : O(n)
//S.C : O(1), but we have used string st which I am ignoring as it's our result