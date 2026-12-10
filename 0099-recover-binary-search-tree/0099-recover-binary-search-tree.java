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
    int i;
    public void fn(TreeNode root){
        if(root==null)return;
        fn(root.left);
        l.add(root.val);
        fn(root.right);
    }
    public void fn2(TreeNode root){
        if(root==null)return;
        fn2(root.left);
        root.val = l.get(i++);
        fn2(root.right);
    }
    public void recoverTree(TreeNode root) {
        l = new ArrayList<>();
        fn(root);
        Collections.sort(l);
        i = 0;
        fn2(root);
    }
}