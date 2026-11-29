class Solution {
    public int countRotations(String s, int k) {
        int n = s.length();
        int score = 0;

        for (int i = 0; i < n - 1; i++) {
            if (s.charAt(i) == s.charAt(i + 1)) {
                score++;
            }
        }
        int ans = 0;

        if (score == k) {
            ans++;
        }

        for (int i = 0; i < n - 1; i++) {

            if (s.charAt(i) == s.charAt(i + 1)) {
                score--;
            }
            if (s.charAt(i) == s.charAt((i + n - 1) % n)) {
                score++;
            }
            if (score == k) {
                ans++;
            }
        }

        return ans;
    }
}
