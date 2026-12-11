class Solution {
    public int maxSubArray(int[] nums) {
        if (nums.length == 0){
            return 0;
        }

        int currmax = nums[0];
        int max_so_far = nums[0];
        // int st = 0;
        // int ed = 0;
        // int temp = 0;

        for (int i=1; i< nums.length; i++){
            if (nums[i] > currmax+nums[i]){
                currmax  = nums[i];
            }

            else{
                currmax += nums[i];
            }

            if (currmax > max_so_far){
                max_so_far = currmax;
            }

        }

        return max_so_far;

    }
}