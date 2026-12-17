class Solution {
    int count = 0;
    int out = 0;

    public int kthSmallest(TreeNode root, int k) {
        recur(root, k);
        return out;
    }

    public void recur(TreeNode node, int k) {

        if(node == null || count >= k) return;

        recur(node.left, k);

        count++;

        if(count == k) {
            out = node.val;
            return;
        }

        recur(node.right, k);
    }
}