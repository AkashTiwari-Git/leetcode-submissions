/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        HashMap<TreeNode, TreeNode> parent = new HashMap<>();
        HashSet<TreeNode> vis = new HashSet<>();
        dfs(root, parent);
        List<Integer> list = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(target);
        vis.add(target);
        int counter = 0;
        while(!q.isEmpty()){
            int j = q.size();
            for (int i = 0; i < j; i++){
                TreeNode curr = q.poll();
                if (counter == k){
                    // add to list
                    list.add(curr.val);
                }else {
                    TreeNode par = parent.get(curr);

                    if (curr.left != null && !vis.contains(curr.left)) {
                        q.offer(curr.left);
                        vis.add(curr.left);

                    }
                    if (curr.right != null  && !vis.contains(curr.right)) {
                        q.offer(curr.right);
                        vis.add(curr.right);

                    }
                    if (par != null && !vis.contains(par)){
                        vis.add(par);
                         q.offer(par);
                    }

                }
            }
            counter++;
        }
        return list;
    }

    private static void dfs(TreeNode node, HashMap<TreeNode, TreeNode> parent){
        if (node == null) return;

        dfs(node.left, parent);
        if (node.left != null ) parent.put(node.left, node);
        if (node.right != null ) parent.put(node.right, node);
        dfs(node.right, parent);

    }

    
}