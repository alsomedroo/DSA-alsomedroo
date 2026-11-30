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
    public String fn(TreeNode root, HashMap<String, Integer> hm, List<TreeNode> ans){
        if(root==null)return "";
        String a = fn(root.left,hm,ans);
        String b = fn(root.right,hm,ans);
        String x = root.val+"&"+a+"&"+b;
        if(hm.getOrDefault(x,0)==1)ans.add(root);
        hm.put(x,hm.getOrDefault(x,0)+1);
        return x;
    }
    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        List<TreeNode> ans = new ArrayList<>();
        HashMap<String,Integer> hm = new HashMap<>();
        fn(root,hm,ans);
        return ans;
    }
}