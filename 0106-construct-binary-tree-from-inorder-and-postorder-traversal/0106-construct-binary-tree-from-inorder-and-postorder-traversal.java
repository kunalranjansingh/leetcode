class Solution {
    public TreeNode buildTree(int[] inorder, int[] postorder) {

        int n = inorder.length;

        return helper(inorder, postorder, 0, n - 1, 0, n - 1);
    }

    public TreeNode helper(int[] inorder, int[] postorder,
                           int inStart, int inEnd,
                           int postStart, int postEnd) {

        if(inStart > inEnd) return null;

        int val = postorder[postEnd];
        TreeNode root = new TreeNode(val);

        int mid = inStart;

        while(inorder[mid] != val) {
            mid++;
        }

        int leftSize = mid - inStart;
        int rightSize = inEnd - mid;

        root.left = helper(inorder, postorder,
                           inStart, mid - 1,
                           postStart, postStart + leftSize - 1);

        root.right = helper(inorder, postorder,
                            mid + 1, inEnd,
                            postEnd - rightSize, postEnd - 1);

        return root;
    }
}