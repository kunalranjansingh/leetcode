class Solution {

    Map<Integer, Integer> map = new HashMap<>();
    int idx = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        for(int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        return splitTree(preorder, 0, inorder.length - 1);
    }

    public TreeNode splitTree(int[] preorder, int left, int right) {

        if(left > right) return null;

        int val = preorder[idx++];
        TreeNode root = new TreeNode(val);

        int mid = map.get(val);

        if(mid > left) {
            root.left = splitTree(preorder, left, mid - 1);
        }

        if(mid < right) {
            root.right = splitTree(preorder, mid + 1, right);
        }

        return root;
    }
}