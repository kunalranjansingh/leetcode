class Solution {
    int sum = 0;

    public int rangeSumBST(TreeNode root, int low, int high) {
        inOrd(root, low, high);
        return sum;
    }

    public void inOrd(TreeNode root, int low, int high) {
        if(root == null) {
            return;
        }

        if(root.val > low) {
            inOrd(root.left, low, high);
        }

        if(root.val >= low && root.val <= high) {
            sum += root.val;
        }

        if(root.val < high) {
            inOrd(root.right, low, high);
        }
    }
}