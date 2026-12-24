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
    ArrayList<Integer> ls=new ArrayList<>();

    public List<Integer> postorderTraversal(TreeNode r) {
        if(r==null) return ls;
        postorderTraversal(r.left);
        postorderTraversal(r.right);
        ls.add(r.val);
        return ls;
    }
}