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
    int maxSum = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        // Deque<TreeNode> stack = new ArrayDeque<>();
        // stack.addLast(root);

        if (root == null)
            return 0;

        int leftSum = maxPathSum(root.left);
        int rightSum = maxPathSum(root.right);

        int combo = leftSum + rightSum + root.val;
        leftSum = Math.max(leftSum, leftSum + root.val);
        rightSum = Math.max(rightSum, rightSum + root.val);
        int lrMax = Math.max(leftSum, rightSum);
        int max = Math.max(lrMax, combo);
        return max;
    }
}
