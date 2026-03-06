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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> list=new ArrayList<>();
        int level=0;
        rightside(root,level,list);
        return list;
    }
    public void rightside(TreeNode root,int level,List<Integer> list){
        if(root==null){
            return;
        }
        if(level==list.size()){
            list.add(root.val);
        }
        level++;
        rightside(root.right,level,list);
        rightside(root.left,level,list);
    }
}
