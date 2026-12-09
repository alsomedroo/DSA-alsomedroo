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
    public boolean fn(TreeNode x, TreeNode y){
        if(x==null && y==null)return true;
        if(x==null || y==null)return false;
        if(x.val!=y.val)return false;
        return fn(x.left,y.left) && fn(x.right,y.right);
    }
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if(root==null || subRoot==null)return false;
        boolean x = false;
        if(root.val==subRoot.val) x = fn(root,subRoot);
        if(x==true)return true;
        return isSubtree(root.left,subRoot) || isSubtree(root.right,subRoot);
        //return false;
    }
}