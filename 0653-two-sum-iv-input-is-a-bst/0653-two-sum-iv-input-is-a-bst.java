
class Solution {
    List<Integer> ans = new ArrayList<>();
    public boolean findTarget(TreeNode root, int k) {
        inorder(root);
        int i = 0;
        int j = ans.size() - 1;
        
        
        while(i<j){
            int sum = ans.get(i) + ans.get(j);
            if(sum == k) {
                return true;
            }
            if(sum > k){
                j--;
            }
            else{
                i++;
            }
        }
        return false;
    }
    private void inorder(TreeNode root){
        if(root == null) return ;
        inorder(root.left);
        ans.add(root.val);
        inorder(root.right);
        
    }
    
    
    
}