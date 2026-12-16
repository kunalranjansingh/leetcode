
class Solution {
    public boolean checkTree(TreeNode root) {
        if (root == null || root.left == null || root.right == null) return false;

        int sum = root.left.val + root.right.val;
        if(sum == root.val) return true;

        return false;
    }
    
}