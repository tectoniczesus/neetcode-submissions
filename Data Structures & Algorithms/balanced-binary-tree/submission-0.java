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
    public boolean isBalanced(TreeNode root) {
        if(root==null) return true;
        int LH = height(root.left);
        int RH = height(root.right);
        if(Math.abs(LH-RH)>1){
            return false;
        }
        return isBalanced(root.left)&&isBalanced(root.right);

    } 
    public int height(TreeNode root){
        if(root==null){
            return 0;
        }
        int LH = height(root.left);
        int RH = height(root.right);
        return 1+Math.max(LH,RH);
    }
}
