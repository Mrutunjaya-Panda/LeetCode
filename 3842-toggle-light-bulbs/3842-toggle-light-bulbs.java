class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        //since bulbs are from 1 to 100 i.e we need 1-based indexing.
        boolean[] on = new boolean[101];
        for(int bulb : bulbs){
            //i.e if on->off, if off->on.
            on[bulb] = !on[bulb];
        }
        List<Integer> res = new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(on[i]){
                res.add(i);
            }
        }
        return res;
    }
}