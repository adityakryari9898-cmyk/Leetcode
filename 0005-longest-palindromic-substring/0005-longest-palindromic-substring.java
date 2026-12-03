class Solution {
    public String longestPalindrome(String s) {
        int start = 0, maxLen = 1;

        for (int center = 0; center < s.length(); center++) {
            int odd = expand(s, center, center);       // e.g. "aba"
            int even = expand(s, center, center + 1);  // e.g. "abba"
            int len = Math.max(odd, even);

            if (len > maxLen) {
                maxLen = len;
                start = center - (len - 1) / 2;
            }
        }

        return s.substring(start, start + maxLen);
    }

    // Expands outward from (l, r) and returns the palindrome length
    private int expand(String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
        }
        return r - l - 1;  // loop overshoots by one on each side
    }
}