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
    public int kthSmallest(TreeNode root, int k) {
        Queue<TreeNode> que = new LinkedList<>();
        List<Integer> values = new ArrayList<>();

        que.offer(root);

        while (!que.isEmpty()) {

            TreeNode node = que.poll();

            values.add(node.val);

            if (node.left != null) {
                que.offer(node.left);
            }

            if (node.right != null) {
                que.offer(node.right);
            }
        }

        Collections.sort(values);


        return values.get(k-1);
    }
}