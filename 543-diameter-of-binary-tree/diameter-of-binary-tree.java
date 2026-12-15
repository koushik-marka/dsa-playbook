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
    int max=0;
    int height(TreeNode root){
        if(root==null) return 0;
        if(root.left==null && root.right==null) return 1;
        if(root.right==null){
            return height(root.left)+1;
        }
        if(root.left==null){
            return height(root.right)+1;
        }
        
        return Math.max(height(root.left),height(root.right))+1;
    }
    void pre(TreeNode root){
        if(root==null) return;
        int l=height(root.left);
        int r=height(root.right);
        if(l+r>max) max=l+r;
        pre(root.left);
        pre(root.right);
    }
    
    public int diameterOfBinaryTree(TreeNode root) {
        pre(root);
        return max;
    }
}