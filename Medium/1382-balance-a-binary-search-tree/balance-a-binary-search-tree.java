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
    public TreeNode balanceBST(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        inorder(root, list);
        int mid = (list.size()) / 2;

        TreeNode newRoot = createTree(list, 0, list.size()-1);
        return newRoot;
    }

    private static TreeNode createTree(List<Integer> list, int l, int h){
        if (l > h) return null;

        int mid = (l+h) / 2;
        TreeNode root = new TreeNode(list.get(mid));

        root.left = createTree(list, l, mid-1);
        root.right = createTree(list, mid+1, h);
        return root;
    }

    private static void inorder(TreeNode root, List<Integer> list){
        if (root == null) return;

        inorder(root.left, list);
        list.add(root.val);

        inorder(root.right, list);
    }


}