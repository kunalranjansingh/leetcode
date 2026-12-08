class Solution {
    public int minimumPairRemoval(int[] nums) {
        int count = 0;
        int n = nums.length;

        while (true) {
            boolean sorted = true;

            for (int i = 0; i < n - 1; i++) {
                if (nums[i] > nums[i + 1]) {
                    sorted = false;
                    break;
                }
            }

            if (sorted) {
                return count;
            }

            int min = Integer.MAX_VALUE;
            int index = 0;

            for (int i = 0; i < n - 1; i++) {
                if (nums[i] + nums[i + 1] < min) {
                    min = nums[i] + nums[i + 1];
                    index = i;
                }
            }

            nums[index] = min;

            for (int i = index + 1; i < n - 1; i++) {
                nums[i] = nums[i + 1];
            }

            n--;
            count++;
        }
    }
}