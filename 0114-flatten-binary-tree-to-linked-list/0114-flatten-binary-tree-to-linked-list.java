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
    TreeNode x = null;
    public void fn(TreeNode root){
        if(root==null)return;
        fn(root.right);
        fn(root.left);
        root.right = x;
        root.left = null;
        x = root;
    }
    public void flatten(TreeNode root) {
        fn(root);
    }
}