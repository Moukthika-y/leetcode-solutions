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
            TreeNode dummy = new TreeNode();
        TreeNode curr = dummy;
    void inorder(TreeNode root)
    {
        if(root==null)
            return;

        inorder(root.left);
        TreeNode tree = new TreeNode(root.val);
        curr.right = tree;
        curr = tree;
        inorder(root.right);
    }
    public TreeNode increasingBST(TreeNode root) {

        inorder(root);
        return dummy.right;
    }
}