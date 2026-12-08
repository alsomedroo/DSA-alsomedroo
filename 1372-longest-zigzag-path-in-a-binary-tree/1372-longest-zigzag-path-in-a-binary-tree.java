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
    public void fn(TreeNode root, int c, boolean b){
        if(root==null)return;
        if(c>ans)ans = c;
        if(b){
            fn(root.left,c+1,!b);
            fn(root.right,1,b);
        }else{
            fn(root.left,1,b);
            fn(root.right,c+1,!b);
        }
    }
    public int longestZigZag(TreeNode root) {
        ans = 0;
        if(root==null)return 0;
        fn(root.left,1,false);
        fn(root.right,1,true);
        return ans;
    }
}