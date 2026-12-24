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

    public List<Integer> preorderTraversal(TreeNode r) {
        if(r==null) return ls;
        ls.add(r.val);
        preorderTraversal(r.left);
        preorderTraversal(r.right);
        return ls;
    }
}