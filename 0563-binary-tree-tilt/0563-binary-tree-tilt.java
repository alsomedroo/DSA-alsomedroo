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
    int sum;
    public int fn(TreeNode root){
        if(root==null)return 0;
        int x = fn(root.left);
        int y = fn(root.right);
        sum+=Math.abs(x-y);
        return x+y+root.val;
    }
    public int findTilt(TreeNode root) {
        sum = 0;
        fn(root);
        return sum;
    }
}