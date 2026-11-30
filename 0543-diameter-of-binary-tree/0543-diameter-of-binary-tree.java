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
    public int fn(TreeNode root){
        if(root==null)return 0;
        int x = fn(root.left);
        int y = fn(root.right);
        ans = Math.max(ans,x+y);
        return 1+Math.max(x,y);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        ans = 0;
        fn(root);
        return ans;
    }
}