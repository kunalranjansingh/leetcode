class Solution {
    int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        longestPath(root);
        return diameter;
    }

    private int longestPath(TreeNode root) {

        if(root == null) {
            return 0;
        }

        int leftLongestPath = longestPath(root.left);
        int rightLongestPath = longestPath(root.right);

        diameter = Math.max(diameter, leftLongestPath + rightLongestPath);

        return Math.max(leftLongestPath, rightLongestPath) + 1;
    }
}