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
    public int goodNodes(TreeNode root) {
         int maxSoft = Integer.MIN_VALUE;
         return helper(root,maxSoft);

    }
    public int helper(TreeNode root, int maxSoft){
     if(root==null) return 0;

     int count=0;
     if(root.val>=maxSoft){
        count++;
     }
     maxSoft = Math.max(maxSoft,root.val);
     count+=helper(root.left,maxSoft);
     count+=helper(root.right,maxSoft);
     return count;
    }
}
