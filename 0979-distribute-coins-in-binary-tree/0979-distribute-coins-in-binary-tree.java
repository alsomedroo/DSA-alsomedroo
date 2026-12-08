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
        if(root==null) return 0;
        int x = fn(root.left);
        int y = fn(root.right);
        ans+=Math.abs(x)+Math.abs(y);
        return root.val-1+x+y;
    }
    public int distributeCoins(TreeNode root) {
        ans = 0;
        fn(root);
        return ans;
    }
}