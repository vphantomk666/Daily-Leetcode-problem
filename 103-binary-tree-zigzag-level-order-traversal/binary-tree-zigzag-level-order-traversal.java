/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> res = new ArrayList<>();

        if (root == null) return res;

        Queue<TreeNode> que = new LinkedList<>();
        que.offer(root);

        boolean zigzag = false;

        while (!que.isEmpty()) {

            int n = que.size();
            List<Integer> level = new ArrayList<>();

            for (int i = 0; i < n; i++) {

                TreeNode node = que.poll();

                level.add(node.val);

                if (node.left != null) {
                    que.offer(node.left);
                }

                if (node.right != null) {
                    que.offer(node.right);
                }
            }

            if (zigzag) {
                Collections.reverse(level);
            }

            res.add(level);

            zigzag = !zigzag;
        }

        return res;
    }
}
