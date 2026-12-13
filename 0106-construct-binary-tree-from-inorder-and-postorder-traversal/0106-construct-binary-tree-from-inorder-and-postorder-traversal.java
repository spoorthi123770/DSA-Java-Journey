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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        return solve(inorder,postorder,0,inorder.length-1,0,postorder.length-1);
    }
    public TreeNode solve(int[] inorder,int[] postorder,int inStart,int inEnd,int postStart,int postEnd){
        if(inStart>inEnd || postStart>postEnd){
            return null;
        }
        int rootval=postorder[postEnd];
        TreeNode root=new TreeNode(rootval);
        int index=inStart;
        while(inorder[index]!=rootval){
            index++;
        }
        int leftSize=index-inStart;
        root.left=solve(inorder,postorder,inStart,index-1,postStart,postStart+leftSize-1);
        root.right=solve(inorder,postorder,index+1,inEnd,postStart+leftSize,postEnd-1);
        return root;
    }
}