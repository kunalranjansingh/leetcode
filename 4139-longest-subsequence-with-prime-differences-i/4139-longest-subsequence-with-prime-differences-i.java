
class Solution {
    public int longestGoodSubsequence(int[] nums) {

        int n = nums.length;

        int result;

        if (n % 2 == 0) {
            result = n / 2;
        } else {
            result = n / 2 + 1;
        }

        return result;
    }
}
