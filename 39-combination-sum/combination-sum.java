class Solution {

    List<List<Integer>> res = new ArrayList<>();

    private void solve(int[] nums, int target, List<Integer> temp, int i) {

        if (target == 0) {
            res.add(new ArrayList<>(temp));
            return;
        }

        if (i == nums.length || target < 0) {
            return;
        }

        temp.add(nums[i]);
        solve(nums, target - nums[i], temp, i);

        temp.remove(temp.size() - 1);

        solve(nums, target, temp, i + 1);
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        res = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        solve(candidates, target, temp, 0);

        return res;
    }
}