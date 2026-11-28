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
class BSTIterator {

    TreeNode root = new TreeNode();
    TreeNode dummy = new TreeNode();
    TreeNode curr = dummy;
    TreeNode temp;
    public BSTIterator(TreeNode root) {
        this.root = root;
        inorder(root);
        temp = dummy.right;
    }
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
    public int next() {
        int n = temp.val;
        temp=temp.right;
        return n;

    }
    
    public boolean hasNext() {
        if(temp!=null)
            return true;
        else
            return false;
    }
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */