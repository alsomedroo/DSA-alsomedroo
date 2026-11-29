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
    List<Integer> l;
    public void fn(TreeNode root){
        if(root==null)return;
        l.add(root.val);
        fn(root.left);
        fn(root.right);
    }
    public void flatten(TreeNode root) {
        l = new ArrayList<>();
        if(root==null)return;
        fn(root);
        root.left = null;
        int n = l.size();
        TreeNode t = root;
        for(int i = 1 ; i<n ; i++){
            TreeNode x = new TreeNode(l.get(i));
            t.right = x;
            t = t.right;
        }
        
    }
}