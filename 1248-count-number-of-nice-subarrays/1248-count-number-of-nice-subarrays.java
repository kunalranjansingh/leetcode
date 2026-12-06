class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int left = 0;
        int right = 0;
        int sum = 0;
        int count = 0;
        int ans = 0;
        while (right < nums.length) {
            sum += nums[right] % 2;
            while (sum > k) {
                sum -= nums[left] % 2;
                left++;
                count = 0;
            }
            while (sum == k && nums[left] % 2 == 0) {
                count++;
                left++;
            }
            if (sum == k) {
                ans += count + 1;
            }
            right++;
        }
        return ans;
    }
}