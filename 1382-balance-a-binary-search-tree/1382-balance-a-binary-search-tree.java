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
    public TreeNode fn2(int i, int j){
        if(i>j)return null;
        int m = i+(j-i)/2;
        TreeNode root = new TreeNode(l.get(m));
        root.left = fn2(i,m-1);
        root.right = fn2(m+1,j);
        return root;
    }
    public TreeNode balanceBST(TreeNode root) {
        i = 0;
        l = new ArrayList<>();
        fn(root);
        return fn2(0,l.size()-1);
    }
}