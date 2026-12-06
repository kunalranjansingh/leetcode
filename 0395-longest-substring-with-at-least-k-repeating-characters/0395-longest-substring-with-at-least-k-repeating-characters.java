class Solution {
    public int longestSubstring(String s, int k) {
        int max = 0;

        for (int i = 1; i <= 26; i++) {
            int[] freq = new int[26];

            int left = 0;
            int right = 0;
            int unique = 0;
            int count = 0;

            while (right < s.length()) {
                if (unique <= i) {
                    int ch = s.charAt(right) - 'a';

                    if (freq[ch] == 0) {
                        unique++;
                    }
                    freq[ch]++;

                    if (freq[ch] == k) {
                        count++;
                    }

                    right++;
                } else {
                    int ch = s.charAt(left) - 'a';
                    if (freq[ch]== k) {
                        count--;
                    }
                    freq[ch]--;
                    if (freq[ch]== 0) {
                        unique--;
                    }
                    left++;
                }
                if (unique == i && unique == count) {
                    max = Math.max(max, right - left);
                }
            }
        }
        return max;
    }
}