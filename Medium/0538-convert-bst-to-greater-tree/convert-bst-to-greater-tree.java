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
    public TreeNode convertBST(TreeNode root) {
        f(root, 0);
        return root;
    }

    private static int f(TreeNode root, int rs){
        if (root == null) return rs;
        int right = f(root.right, rs);
        root.val += right;
        return f(root.left, root.val);
        
    }
}