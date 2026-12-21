/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        while(root!=null){
            int x = root.val;

            if(p.val<x && q.val<x) root = root.left;

            else if(p.val>x && q.val>x) root = root.right;

            else return root;
        }
        return null;
    }
}