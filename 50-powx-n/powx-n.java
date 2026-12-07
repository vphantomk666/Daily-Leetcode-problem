class Solution {

    private double helper(double x, int n){
        if (n == 0){
            return 1.0;
        }
        double half = helper(x, n/2);
        if (n % 2== 0){
            return half*half;
        }
        else{
            return half * half *x;
        }
    }
    public double myPow(double x, int n) {
        if (n==0){
            return 1.0;
        }

        if (x== 0){
            if (n>0){
                return 0.0;
            }
        }


        double res = helper(x, Math.abs(n));

        return n>0? res : 1.0/res;
    }
}