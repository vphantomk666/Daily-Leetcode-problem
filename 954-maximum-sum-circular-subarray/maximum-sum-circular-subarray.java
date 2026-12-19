class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int total = 0;

        int max_sum = Integer.MIN_VALUE;
        int min_sum = Integer.MAX_VALUE;
        int max_curr = 0;
        int min_curr = 0;


        for(int n : nums){
            max_curr = Math.max(n, max_curr+n);
            max_sum = Math.max(max_sum, max_curr);

            min_curr = Math.min(n, min_curr+n);
            min_sum = Math.min(min_sum, min_curr);


            total += n; 
        }

        if (max_sum < 0){
            return max_sum;
        }

        return Math.max(max_sum, total - min_sum);

    }
}