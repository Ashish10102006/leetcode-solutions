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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans= new ArrayList<>();

        helper(root, ans, new StringBuilder());

        return ans;
    }
    public void helper(TreeNode node,List<String> ans,StringBuilder curr)
    {
        if(node==null)
        {
            return;
        }

        int len = curr.length();

        if (curr.length() > 0) {
            curr.append("->");
        }

        curr.append(node.val);

        if(node.left==null && node.right==null)
        { 
            ans.add(curr.toString());
        }

        helper(node.left,ans,curr);
        helper(node.right,ans,curr);

        // Backtracking
        curr.setLength(len);
    }
}