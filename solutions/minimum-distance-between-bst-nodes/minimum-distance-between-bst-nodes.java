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
    ArrayList<Integer> l= new ArrayList<>();
    void inorder(TreeNode root)
    {
        if(root==null)
            return;
        inorder(root.left);
        l.add(root.val);
        inorder(root.right);
    }
    public int minDiffInBST(TreeNode root) {
        inorder(root);
        int min =100001;
        for(int i=0;i<l.size()-1;i++)
        {
            if(l.get(i+1)-l.get(i)<min)
                min = l.get(i+1)-l.get(i);
        }
        return min;
    }
}