class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder(s);
        for(int i=1;i<n;i+=2){
            //since we are only worried about replacing odd places.
            char replace = (char)(s.charAt(i-1) + (s.charAt(i) - '0'));
            sb.setCharAt(i,replace);

        }
        return sb.toString();
    }
}