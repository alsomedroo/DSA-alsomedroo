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
    int ans;
    public int fn2(TreeNode root, TreeNode x){
        if(x==null)return 0;
        if(root.val==x.val){
            return 1+Math.max(fn2(x,x.left),fn2(x,x.right));
        }else return 0;
    }
    public void fn(TreeNode root){
        if(root==null)return;
        int x = fn2(root,root.left);
        int y = fn2(root,root.right);
        ans = Math.max(ans,x+y);
        fn(root.left);
        fn(root.right);
    }
    public int longestUnivaluePath(TreeNode root) {
        ans = 0;
        fn(root);
        return ans;
    }
}