import java.util.HashMap;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            pos.put(nums[i], i);
        }

        for (int[] op : operations) {
            int a = op[0], b = op[1];
            int i = pos.remove(a);
            nums[i] = b;
            pos.put(b, i);
        }

        return nums;
    }
}