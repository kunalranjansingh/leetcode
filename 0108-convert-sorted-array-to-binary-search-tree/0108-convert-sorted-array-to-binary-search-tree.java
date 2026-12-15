class Solution {

    public TreeNode sortedArrayToBST(int[] nums) {

        int n = nums.length;

        if (n == 0) {
            return null;
        }

        return helpFunction(nums, 0, n - 1);
    }

    private TreeNode helpFunction(int[] arr, int i, int j) {

        if (i > j) {
            return null;
        }

        int mid = (i + j) / 2;

        TreeNode root = new TreeNode(arr[mid]);

        root.left = helpFunction(arr, i, mid - 1);

        root.right = helpFunction(arr, mid + 1, j);

        return root;
    }
}