class Solution {
    int count = 0;
    int maxCount = 0;
    Integer prev = null;

    List<Integer> list = new ArrayList<>();

    public int[] findMode(TreeNode root) {

        inorder(root);

        int[] ans = new int[list.size()];

        for(int i = 0; i < list.size(); i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }

    public void inorder(TreeNode root) {

        if(root == null) return;

        inorder(root.left);

        if(prev != null && prev == root.val) {
            count++;
        } else {
            count = 1;
        }

        if(count > maxCount) {
            maxCount = count;
            list.clear();
            list.add(root.val);
        } else if(count == maxCount) {
            list.add(root.val);
        }

        prev = root.val;

        inorder(root.right);
    }
}