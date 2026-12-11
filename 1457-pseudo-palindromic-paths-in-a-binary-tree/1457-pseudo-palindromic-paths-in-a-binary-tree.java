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
    int[] arr;
    int ans;
    public void fn(TreeNode root){
        if(root==null)return;
        arr[root.val]++;
        if(root.left==null && root.right==null){
            int c = 0;
            for(int i = 1; i<=9 ; i++){
                if(arr[i]%2==1)c++;
            }
            if(c<=1)ans++;
        }
        fn(root.left);
        fn(root.right);
        arr[root.val]--;
    }
    public int pseudoPalindromicPaths (TreeNode root) {
        arr = new int[10];
        fn(root);
        return ans;
    }
}