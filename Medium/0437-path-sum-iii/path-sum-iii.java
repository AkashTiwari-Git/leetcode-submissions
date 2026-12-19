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
    public int pathSum(TreeNode root, int targetSum) {
        HashMap<Long, Integer> map = new HashMap<>();
        map.put(0L, 1);
        return f(root, 0L, targetSum, map);
    }

    private static int f(TreeNode root, long runningSum, int target, HashMap<Long, Integer> map) {
        if (root == null) {
            return 0;
        }
        runningSum += root.val;
        int count = map.getOrDefault(runningSum - target, 0);
        map.put(runningSum, map.getOrDefault(runningSum, 0) + 1);

        count += f(root.left, runningSum, target, map) + f(root.right, runningSum, target, map);

        map.put(runningSum, map.get(runningSum) - 1);
        return count;
    }
}