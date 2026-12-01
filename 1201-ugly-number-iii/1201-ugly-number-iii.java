class Solution {
    static long ab;
    static long bc;
    static long ac;
    static long abc;
    static int gcd(int a, int b){
        while(b!=0){
            int temp = b;
            b = a%b;
            a = temp;
        }
        return a;
    }
    static long lcm(long a, long b){
        int a1 = (int) (a);
        int b1 = (int) (b);
        long gc = gcd(a1,b1);
        long l = Math.abs((a/gc)*b);
        return l;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        ab = lcm(a,b);
        bc = lcm(b,c);
        ac = lcm(a,c);
        abc =lcm(a,bc);
        long s = 1;
        long e = (long) 2e9;
        int result  = (int) 2e9;
        while(s<=e){
            long mid = s+(e-s)/2;
            if(countUgly(mid,a,b,c)>=n){
                result =(int) mid;
                e = mid-1;
            }else{
                s = mid+1;
            }
        }
        return result;
    }
    private static long countUgly(long num,int a, int b,int c){
        long cnt = num/a + num/b + num/c;
        cnt-= num/ab;
        cnt-=num/bc;
        cnt-=num/ac;
        cnt+=num/abc;
        return cnt;
    }
}