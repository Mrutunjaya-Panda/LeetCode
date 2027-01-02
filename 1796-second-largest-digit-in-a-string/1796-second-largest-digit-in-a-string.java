class Solution {
    public int secondHighest(String s) {
        int first = -1;
        int second = -1;
        int n = s.length();

        for(int i=0;i<n;i++){
            char curr = s.charAt(i);
            if(Character.isDigit(curr)){
                int dig = curr - '0';
                if(dig > first){
                    second = first;
                    first = dig;
                }else if(dig < first && dig > second){
                    second = dig;
                }
            }
        }
        return second;
    }
}