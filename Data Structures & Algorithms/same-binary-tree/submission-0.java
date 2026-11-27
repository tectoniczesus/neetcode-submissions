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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(q==null && p==null) return true;
        if(q==null || p==null) return false;
        int left = isSameTree(q.left,p.left)?1:0;
        int right = isSameTree(q.right,p.right)?1:0;
        if((left==1 && right == 1) && (p.val==q.val)){
            return true;
        }
        return false;
    }
}
