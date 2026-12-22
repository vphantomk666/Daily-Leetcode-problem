class Solution {
    public int findMin(int[] nums) {
        // int l = 0;
        // int r = nums.length;


        // while (l<r){
        //     int mid = l +(r-l) / 2;

        //     if (nums[l] < nums[mid]){
        //         l = mid+1;
        //     }

        //     if(nums[mid] > rigth){
        //         r = mid-1
        //     }
        // }

        return Arrays.stream(nums).min().getAsInt();

    }
}