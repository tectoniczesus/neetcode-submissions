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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        List<TreeNode> currentNode = new ArrayList<>();
        if(root == null) return res;
        currentNode.add(root);
        while(!currentNode.isEmpty()){
            List<Integer> currentValue = new ArrayList<>();
            List<TreeNode> nextNode = new ArrayList<>();
            for(TreeNode node: currentNode){
                currentValue.add(node.val);
                if(node.left != null) nextNode.add(node.left);
                if(node.right != null) nextNode.add(node.right);
            }
            res.add(currentValue);
            currentNode = nextNode;
        }
        return res;

    }
}
