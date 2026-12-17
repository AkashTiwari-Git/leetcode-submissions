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
    public TreeNode deleteNode(TreeNode root, int key) {
        
        return findNode(root, key);
    }

    private static TreeNode delete(TreeNode node, int k){
        if (node.left == null && node.right == null){
            return null;
        }

        if (node.left == null){
            return node.right;
        }

        if (node.right == null){
            return node.left;
        }
        else {
            int p = predecessor(node);
            findNode(node, p);
            node.val = p;
            return node;
        }

    }

    private static TreeNode findNode(TreeNode root, int key){
        if (root == null) return null;
        if (root.val == key) {
            return delete(root, key);
        }

        if (root.val < key){
            root.right = findNode(root.right, key);
        }
         else {
             root.left = findNode(root.left, key);
        }
         return root;
    }

    private static int predecessor(TreeNode root) {
        if (root == null || root.left == null) return -1;
        TreeNode curr = root.left;
        while(curr.right!=null){
            curr = curr.right;
        }
        return curr.val;
    }
}