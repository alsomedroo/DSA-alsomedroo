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
    public boolean fn(TreeNode root){
        if(root==null)return false;
        boolean x = fn(root.left);
        boolean y = fn(root.right);
        if(x==false)root.left = null;
        if(y==false)root.right = null;
        return (x || y) || root.val==1;

    }
    public TreeNode pruneTree(TreeNode root) {
        boolean x = fn(root);
        if(x==true)return root;
        return null;
    }
}