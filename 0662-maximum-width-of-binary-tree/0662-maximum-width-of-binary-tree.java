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
    public int widthOfBinaryTree(TreeNode root) {
        if(root==null) return 0;
        Queue<Pair> q=new LinkedList<>();
        q.offer(new Pair(root,0));
        int ans=0;
        while(!q.isEmpty()){
            int size=q.size();
            int min=q.peek().index;
            int first=0,last=0;
            for(int i=0;i<size;i++){
                Pair curr=q.poll();
                int index=curr.index-min;
                TreeNode node=curr.node;
                if(i==0) first=index;
                if(i==size-1) last = index;
                if(node.left!=null){
                    q.offer(new Pair(node.left,2*index+1));
                }
                if(node.right!=null){
                    q.offer(new Pair(node.right,2*index+2));
                }
            }
            ans=Math.max(ans,last-first+1);
        }
        return ans;
    }
    class Pair{
        TreeNode node;
        int index;
        Pair(TreeNode node,int index){
            this.node=node;
            this.index=index;
        }
    }
}