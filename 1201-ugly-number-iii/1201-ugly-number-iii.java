class Solution {
    //Approach (Maths + Bianry Search)
    //T.C = O(log(min(a,b,c)))  +  O(log(r - l)) , l = 1, r = 2e9
    //         (lcm setup)        (binary search)
    //S.C : O(1)
    private long ab, bc, ac, abc;
    int a,b,c;
    private long gcd(long x,long y){
        if(x == 0){
            return y;
        }
        if(y == 0){
            return x;
        }
        return gcd(y,x%y);
    }
    // private long gcd(long x, long y) {
    //     while (y != 0) {
    //         long t = x % y;
    //         x = y;
    //         y = t;
    //     }
    //     return x;
    // }

    //lcm
    private long lcm(long x,long y){
        return (x*y)/gcd(x,y);
    }
    private long countUglyNums(long x){
        //with Inclusion-Exclusion principle concept.
        long cnt = x/a+x/b+x/c;
        cnt -= x/ab;
        cnt -= x/bc;
        cnt -= x/ac;
        cnt += x/abc;

        return cnt;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
        ab = lcm(a,b);
        bc = lcm(b,c);
        ac = lcm(a,c);
        abc = lcm(ab,c);

        //apply binary search on answers i.e n.

        long l = 1;
        long r = (long)2e9;
        long res = r;
        while(l<=r){
            long mid = l+(r-l)/2;

            if(countUglyNums(mid) >= n){
                res = mid;
                r = mid-1;
            }else{
                l = mid+1;
            }
            
        }
        return (int)res;
    }
}