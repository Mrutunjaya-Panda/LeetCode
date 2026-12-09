class Solution {
    //Approach : (Check all substring of size sub.length() and use map for efficient check)
    //T.C : O(m*n)
    //S.C : O(M), M = total characters in mappings (since only alphabet and digits - can be treated as constant)
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = s.length();
        int n = sub.length();

        //first form the mapping of each char from mappings.
        Map<Character,Set<Character>> mp = new HashMap<>();
        for(char[] ms:mappings){
            char from = ms[0];
            char to = ms[1];
            // if(!mp.containsKey(from)){
            //     mp.put(from, new HashSet<>());
            // }
            // mp.get(from).add(to);
            //OR
            mp.computeIfAbsent(from, k -> new HashSet<>()).add(to);
        }

        //now make n length window in s and check wheather this subarray matches with sub
        //after replacement or normally.
        for(int i=0;i<m-n+1;i++){
            boolean possible = true;
            for(int j=0;j<n;j++){
                char c1 = s.charAt(i+j);
                char c2 = sub.charAt(j);
                if(c1 != c2){
                    //try with replacement.
                    if(!mp.getOrDefault(c2, Collections.emptySet()).contains(c1)){
                        //then break it is not possible to form sub a substring of s.
                        possible = false;
                        break;
                    }
                }
            }
            if(possible){
                return true;
            }
        }
        return false;
    }
}