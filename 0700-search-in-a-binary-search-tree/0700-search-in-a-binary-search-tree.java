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
    TreeNode ans = null;
    public void find(TreeNode root, int val){
        if(root == null){
            return;
        }
        if(val == root.val){
            ans = root;
            return;
        }
        if(val < root.val){
           find(root.left,val);
        }
        else{
            find(root.right,val);
        }
    }
    public TreeNode searchBST(TreeNode root, int val) {
        if(root == null){
            return null;
        }
        find(root,val);
        return ans;
    }
}