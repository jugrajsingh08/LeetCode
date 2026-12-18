class Solution {
    public double myPow(double x, int n) {
        if(n == 0) return 1;
        // if(n < 0) return 0;
        return (double)Math.pow(x , n);
        
    }
}