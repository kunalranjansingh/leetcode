class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> list = new ArrayList<>();

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {

        if(root == null) return ans;

        targetSum -= root.val;
        list.add(root.val);

        if(root.left == null && root.right == null) {
            if(targetSum == 0) {
                ans.add(new ArrayList<>(list));
            }
        }

        pathSum(root.left, targetSum);
        pathSum(root.right, targetSum);

        list.remove(list.size() - 1);

        return ans;
    }
}