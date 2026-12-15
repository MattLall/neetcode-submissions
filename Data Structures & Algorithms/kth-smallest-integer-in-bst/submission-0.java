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
        Deque<TreeNode> stack = new ArrayDeque<>();

        // stack.addLast(root);
TreeNode node = root;
        while(node!=null){
            stack.addLast(node);
            node=node.left;
        }
int count = 0;
        while(!stack.isEmpty()){
            TreeNode n = stack.removeLast();
            count++;
            if(count==k){
                return n.val;
            }

            if(n.right!=null)stack.addLast(n.right);
        }

        return 0;
    }
}
