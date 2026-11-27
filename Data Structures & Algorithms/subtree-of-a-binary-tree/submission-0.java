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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
          if(root==null) return false;

             if(isSameTree(root, subRoot)) return true;
            if(isSubtree(root.left, subRoot)) return true;
            if(isSubtree(root.right, subRoot)) return true;


         return false;
    }
     public boolean isSameTree(TreeNode p, TreeNode q){
        if(p==null && q==null) return true;
        if(p==null || q==null) return false;
        int left = isSameTree(p.left, q.left)?1:0;
        int righ = isSameTree(p.right,q.right)?1:0;

        
        if((left==1 &&righ==1) && (p.val==q.val))return true;
        return false;

      }
}
