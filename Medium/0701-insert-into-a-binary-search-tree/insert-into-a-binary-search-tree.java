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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        // f(root, val);
        return f(root, val);
    }

    private static TreeNode f(TreeNode node, int val){
        // base case 
        if (node == null){
            TreeNode temp = new TreeNode(val);
            return temp;
        }

        // go left 
        if (node.val > val) {
            node.left = f(node.left, val);
        }
        if (node.val < val){
            node.right = f(node.right, val);
        }
        return node;
    }
}