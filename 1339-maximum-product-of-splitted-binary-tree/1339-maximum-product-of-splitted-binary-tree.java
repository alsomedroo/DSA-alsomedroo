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
    long sum;
    long ans;
    int m = 1000000007;
    public void fnsum(TreeNode root){
        if(root==null)return;
        sum+=root.val;
        fnsum(root.left);
        fnsum(root.right);
    }
    public long fn(TreeNode root){
        if(root==null)return 0;
        long x = fn(root.left);
        long y = fn(root.right);
        long a = x+y+root.val;
        ans = Math.max(ans,a*(sum-a));
        return a;
    }
    public int maxProduct(TreeNode root) {
        ans = Integer.MIN_VALUE;
        sum=0;
        fnsum(root);
        fn(root);
        return (int)(ans%m);
    }
}