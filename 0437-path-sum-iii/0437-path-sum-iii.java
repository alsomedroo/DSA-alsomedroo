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
    public void fn2(TreeNode root, long t, long c){
        if(root==null)return;
        if(c+root.val==t)ans++;
        fn2(root.left,t,c+root.val);
        fn2(root.right,t,c+root.val);
    }  
    public void fn(TreeNode root, long t){
        if(root==null)return;
        fn2(root,t,0);
        fn(root.left,t);
        fn(root.right,t);
    }
    public int pathSum(TreeNode root, int t) {
        ans = 0;
        fn(root,t);
        return ans;
    }
}