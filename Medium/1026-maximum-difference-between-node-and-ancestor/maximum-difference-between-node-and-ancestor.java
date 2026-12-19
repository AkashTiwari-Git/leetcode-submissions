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
    public int maxAncestorDiff(TreeNode root) {
        return f(root,root.val, root.val);
    }

    private static int f(TreeNode root, int max, int min){
        if (root == null) return 0;

        int v = Math.max(Math.abs(root.val - max), Math.abs(root.val - min));

        int left = f(root.left, Math.max(root.val, max), Math.min(root.val, min));
        int right = f(root.right, Math.max(root.val, max), Math.min(root.val, min));
        

        return Math.max(v, Math.max(left, right));
    }
}