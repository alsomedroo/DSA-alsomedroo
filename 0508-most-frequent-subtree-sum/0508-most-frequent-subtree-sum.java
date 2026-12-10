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
 **/
class Solution {
    HashMap<Integer,Integer> hm;
    public int fn(TreeNode root){
        if(root==null)return 0;
        int l = fn(root.left);
        int r = fn(root.right);
        hm.put(l+r+root.val,hm.getOrDefault(l+r+root.val,0)+1);
        return root.val+l+r;
    }
    public int[] findFrequentTreeSum(TreeNode root) {
        hm = new HashMap<>();
        fn(root);
        int m = 0;
        int n = 0;
        for(int x : hm.values()){
            if(x>m){
                m = x;
                n = 1;
            }else if(x==m)n++;
        } 
        int[] arr = new int[n];
        int i = 0;
        for(int x: hm.keySet()) if(hm.get(x)==m)arr[i++]=x;
        return arr;
    }
}