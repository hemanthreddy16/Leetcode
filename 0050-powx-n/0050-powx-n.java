class Solution {
    public double myPow(double x, int n) {
        long N = n;

        if (N < 0) {
    return 1.0 / power(x, -N, 1);
}

        return power(x, N,1);
    }

    public double power(double x, long n,double ans) {
        if (n == 0) {
            return ans;
        }
        if(n%2!=0){
            ans*=x;
        }
        return power(x*x,n/2,ans);

       

        
    }
}