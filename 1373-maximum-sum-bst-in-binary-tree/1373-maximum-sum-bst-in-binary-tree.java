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
class Xit{
    int sum;
    int min;
    int max;
    public Xit(int s, int ma, int mi){
        sum = s;
        min = mi;
        max = ma;
    }
}
class Solution {
    int ans = 0;
    public Xit fn(TreeNode root){
        if(root==null)return new Xit(0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        Xit l = fn(root.left);
        Xit r = fn(root.right);

        if(l.max<root.val && r.min>root.val){
            int csum = l.sum+r.sum+root.val;
            ans = Math.max(ans,csum);
            int cmax = Math.max(root.val,r.max);
            int cmin = Math.min(root.val,l.min);
            return new Xit(csum,cmax,cmin);
        }
        return new Xit(0,Integer.MAX_VALUE, Integer.MIN_VALUE);
    }
    public int maxSumBST(TreeNode root) {
        fn(root);
        return ans;
    }
}