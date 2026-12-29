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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return construct(preorder, 0, preorder.length-1, inorder, 0, inorder.length - 1);
    }

    public TreeNode construct(int[] preorder, int preStart, int preEnd, int[] inorder, int inStart, int inEnd) {

        if (preStart > preEnd || inStart > inEnd) {
            return null;
        }

        TreeNode root = new TreeNode(preorder[preStart]);

        int mid = inStart;

        while(inorder[mid] != root.val) {
            mid++;
        }

        int leftsize = mid - inStart;


        root.left = construct(preorder, preStart + 1, preStart + leftsize,inorder, inStart, mid - 1);

        root.right = construct(preorder, preStart + 1 + leftsize, preEnd,inorder, mid + 1 , inEnd);

        return root;
    }
}
