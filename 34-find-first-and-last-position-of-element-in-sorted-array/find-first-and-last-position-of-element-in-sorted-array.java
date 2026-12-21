class Solution {
    public int[] searchRange(int[] nums, int target) {
        int i = 0;
        int j = nums.length;

        while (i < j) {
            int mid = i + (j - i) / 2;

            if (nums[mid] < target) {
                i = mid + 1;
            } else {
                j = mid;
            }
        }

        if (i == nums.length || nums[i] != target) {
            return new int[]{-1, -1};
        }

        int first = i;

        j = nums.length;

        while (i < j) {
            int mid = i + (j - i) / 2;

            if (nums[mid] <= target) {
                i = mid + 1;
            } else {
                j = mid;
            }
        }

        return new int[]{first, i - 1};
    }
}