class Solution {
    static final long MOD = 1_000_000_007;
    static long power(long x,long n){
        if(n==0)return 1;

        long half = power(x,n/2);
        long result = (half * half) % MOD;
        if(n%2 == 1)
            result = (result * x) % MOD;
        return result;
        
    }   
    public int countGoodNumbers(long n) {
        long evenpos = (n+1)/2;
        long oddpos = n/2;

        return (int) ((power(5,evenpos) * power(4,oddpos)) % MOD);

    }
}