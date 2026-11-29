/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public void fn(TreeNode root, StringBuilder s){
        if(root==null){
            s.append("N,");
            return;
        }
        s.append(root.val).append(",");
        fn(root.left,s);
        fn(root.right,s);
    }
    public String serialize(TreeNode root) {
        StringBuilder s = new StringBuilder();
        fn(root,s);
        return s.toString();
    }

    // Decodes your encoded data to tree.
    int it;
    public TreeNode fn(String[] s){
        if(s[it].equals("N")){
            it++;
            return null;
        }
        TreeNode root = new TreeNode(Integer.parseInt(s[it++]));
        root.left = fn(s);
        root.right = fn(s);
        return root;
    }
    public TreeNode deserialize(String data) {
        String[] s = data.split(",");
        it = 0;
        return fn(s);
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// String tree = ser.serialize(root);
// TreeNode ans = deser.deserialize(tree);
// return ans;