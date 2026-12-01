class Solution {
    private long gcd(long A, long B){
        return B == 0 ? A : gcd(B, A % B);
    }

    private long lcm(long A, long B){

        return A / gcd(A , B) * B;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long A=a, B=b, C=c;
        long ab = lcm(A, B), ac = lcm(A,C), bc = lcm(B, C), abc = lcm(ab, C);

        long lo = 1, hi = 2000000000L;
        while(lo < hi){
            long mid = lo + (hi - lo) / 2;
            long cnt = mid / A + mid / B + mid / C - mid / ab - mid / ac - mid / bc + mid / abc;
            if(cnt >= n) hi = mid;
            else lo = mid + 1;
        }

        return (int) lo;

    }
}