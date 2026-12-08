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
    public void fn(TreeNode root, int x, int y){
        if(root==null)return;
        x = Math.min(x,root.val);
        y = Math.max(y,root.val);
        ans = Math.max(ans,y-x);
        fn(root.left,x,y);
        fn(root.right,x,y);
    }
    public int maxAncestorDiff(TreeNode root) {
        ans = 0;
        fn(root, root.val, root.val);
        return ans;
    }
}