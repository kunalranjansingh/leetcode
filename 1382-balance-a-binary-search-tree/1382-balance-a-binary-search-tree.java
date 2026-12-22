class Solution {
    List<Integer> list = new ArrayList<>();

    public TreeNode balanceBST(TreeNode root) {
        inorder(root);
        return construct(0, list.size() - 1);
    }

    public void inorder(TreeNode root) {
        if(root == null) return;

        inorder(root.left);
        list.add(root.val);
        inorder(root.right);
    }

    public TreeNode construct(int left, int right) {
        if(left > right) return null;

        int mid = left + (right - left) / 2;

        TreeNode root = new TreeNode(list.get(mid));

        root.left = construct(left, mid - 1);
        root.right = construct(mid + 1, right);

        return root;
    }
}