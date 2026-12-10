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
    public void fn(TreeNode root, int x){
        if(root==null)return;
        if(root.val>=x)ans++;
        fn(root.left,Math.max(x,root.val));
        fn(root.right,Math.max(x,root.val));
    }
    
    public int goodNodes(TreeNode root) {
        ans = 0;
        fn(root,root.val);
        return ans;
    }
}