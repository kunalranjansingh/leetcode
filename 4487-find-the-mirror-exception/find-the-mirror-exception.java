class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        for (int num : nums) {
            int rev = 0;
            int n = num;

            while (n > 0) {
                rev = rev * 10 + n % 10;
                n /= 10;
            }

            if (!set.contains(rev)) {
                return num;
            }
        }

        return -1;
    }
}
