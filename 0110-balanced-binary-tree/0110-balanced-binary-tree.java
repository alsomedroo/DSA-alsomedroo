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
    boolean ans;
    public int fn(TreeNode root){
        if(root==null)return 0;
        int x = fn(root.left);
        int y = fn(root.right);
        if(Math.abs(x-y)>1)ans = false;
        return 1+Math.max(x,y);

    }
    public boolean isBalanced(TreeNode root) {
        ans = true;
        fn(root);
        return ans;
    }
}