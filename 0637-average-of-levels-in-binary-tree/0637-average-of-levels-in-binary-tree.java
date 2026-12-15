
class Solution {
    public List<Double> averageOfLevels(TreeNode root) {

        List<Double> ans = new ArrayList<>();

        if(root == null) return ans;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while(!queue.isEmpty()) {

            int size = queue.size();

            double sum = 0;
            int count = 0;

            for(int i = 0; i < size; i++) {

                TreeNode node = queue.remove();

                sum += node.val;
                count++;

                if(node.left != null) {
                    queue.add(node.left);
                }

                if(node.right != null) {
                    queue.add(node.right);
                }
            }

            double avg = sum / count;
            ans.add(avg);
        }

        return ans;
    }
}
