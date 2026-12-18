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

    class Pair{
        TreeNode node;
        int index;
        Pair(TreeNode node, int index){
            this.node = node;
            this.index = index;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 1));
        int max = 0;
        int level = 1;
        while(!q.isEmpty()) {
            int k = q.size();
            int first = q.peek().index;
            Pair last = null;
            for (int i = 0; i < k; i++){
                last = q.poll();
                TreeNode c = last.node;
                // int index = last.index;
                int index = last.index - first;
                if (c.left !=null)  {
                    q.offer(new Pair(c.left, 2*index));
                } 
                if (c.right !=null) {
                    q.offer(new Pair(c.right, 2*index+1));
                }
            }
            max = Math.max(max, last.index - first + 1);
        }
        return max;
    }
}