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
    public int goodNodes(TreeNode root) {
        int res = 0;

        Queue<Pair<TreeNode,Integer>> queue = new LinkedList<>();

        queue.offer(new Pair<>(root,Integer.MIN_VALUE));

        while(!queue.isEmpty()) {

            Pair<TreeNode, Integer> pair = queue.poll();

            TreeNode node = pair.getKey();
            int maxSoFar = pair.getValue();

            if(node.val >= maxSoFar) {
                res++;
            }

            if(node.left != null) { queue.offer(new Pair<>(node.left, Math.max(maxSoFar, node.val))); }
            if(node.right != null) { queue.offer(new Pair<>(node.right, Math.max(maxSoFar, node.val))); }

        }

        return res;
    }
}
