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
    public int amountOfTime(TreeNode root, int start) {
        TreeNode[] arr = new TreeNode[1];
        HashMap<TreeNode, TreeNode> parent = new HashMap<>();
        HashSet<TreeNode> infected = new HashSet<>();
        dfs(root, start, arr, parent);
        TreeNode target = arr[0];
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(target);
        infected.add(target);
        int count = -1;
        while(!q.isEmpty()){
            int k = q.size();
            for (int i = 0; i < k; i++){
                TreeNode curr = q.poll();
                TreeNode par = parent.get(curr);
                if (curr.left != null && !infected.contains(curr.left)){
                    q.offer(curr.left);
                    infected.add(curr.left);
                }
                if (curr.right != null && !infected.contains(curr.right)){
                    q.offer(curr.right);
                    infected.add(curr.right);
                }
                if (par != null && !infected.contains(par)){
                    q.offer(par);
                    infected.add(par);
                }
            }
            count++;
        }
        return count;
    }

    private static void dfs(TreeNode root, int start, TreeNode[] arr, HashMap<TreeNode, TreeNode> parent){
        if (root==null) return;
        if (root.val == start){
            arr[0] = root;
        }

        
        dfs(root.left, start, arr, parent);
        if (root.left != null) parent.put(root.left, root);
        if (root.right != null) parent.put(root.right, root);

        dfs(root.right, start, arr, parent);
    }
}