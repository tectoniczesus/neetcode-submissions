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
    static int idx=0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        idx=0;
       return createTree(preorder,inorder,0,inorder.length-1); 
    }
   public TreeNode createTree(int[]preorder, int []inorder, int start,int end){ 
     
      if(start>end)return null;
      int rootVal = preorder[idx++];
      TreeNode root = new TreeNode(rootVal);
      int i = start;
      while(rootVal!=inorder[i]){
        i++;
      }
      root.left = createTree(preorder,inorder,start,i-1);
      root.right = createTree(preorder,inorder,i+1,end);
      return root;
      

   }
}
