class Solution {
    public long maxProduct(int[] nums) {
        long first = 0, second = 0;

        for (int num : nums) {
            num = Math.abs(num);

            if (num > first) {
                second = first;
                first = num;
            } else if (num > second) {
                second = num;
            }
        }

        return first * second * 100000L;
    }
}