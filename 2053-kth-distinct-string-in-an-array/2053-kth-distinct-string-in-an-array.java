class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        Set<String> distinct = new HashSet<>();
        Set<String> duplicate = new HashSet<>();
        for(String str : arr){
            if(duplicate.contains(str)){
                //it is already duplicate.
                continue;
            }else if(distinct.contains(str)){
                //it is a duplicate.
                distinct.remove(str);
                duplicate.add(str);
            }else{
                distinct.add(str);
            }
        }

        //now traverse through the array.
        for(String str : arr){
            if(distinct.contains(str)){
                //means we found 1 distinct
                k--;
            }
            if(k == 0){
                return str;
            }
        }
        return "";
    }
}