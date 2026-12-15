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
    int s=0;
    void fun(TreeNode root,int l,int h){
        if(root==null) return;
        if(root.val>=l && root.val<=h){
            s+=root.val;
        }
        if(root.val>l){
            fun(root.left,l,h);
        }
        fun(root.right,l,h);
    }
    public int rangeSumBST(TreeNode root, int low, int high) {
        fun(root,low,high);
        return s;
    }
}