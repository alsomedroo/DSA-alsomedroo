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
    TreeNode x;
    TreeNode y;
    TreeNode a;
    TreeNode b;
    public void fn(TreeNode root){
        if(root==null)return;
        fn(root.left);
        if(x!=null && x.val>root.val){
            if(a==null){
                a = x;
                y = root;
            }
            else b = root;
        }
        x = root;
        fn(root.right);
    }
    public void recoverTree(TreeNode root) {
        x = null;
        y = null;
        a = null;
        b = null;
        fn(root);
        if(a!=null && b!=null){
            int t = a.val;
            a.val = b.val;
            b.val = t;
        }else if(y!=null && a!=null){
            int t = a.val;
            a.val = y.val;
            y.val = t;
        }
    }
}