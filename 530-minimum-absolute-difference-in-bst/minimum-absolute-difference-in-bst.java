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

    int prev = -1;
    int minDiff = Integer.MAX_VALUE;
    boolean first = true;

    public int getMinimumDifference(TreeNode root) {
        inorder(root);
        return minDiff;
    }

    public void inorder(TreeNode root) {

        if (root == null) return;

        inorder(root.left);

        if (!first) {
            minDiff = Math.min(minDiff, root.val - prev);
        }

        prev = root.val;
        first = false;

        inorder(root.right);
    }
}