class Solution {

    int start = 0;
    int maxLen = 0;

    private void solve(String s, int l, int r) {

        if (l < 0 || r >= s.length() ||
            s.charAt(l) != s.charAt(r)) {
            return;
        }

        int len = r - l + 1;

        if (len > maxLen) {
            maxLen = len;
            start = l;
        }

        solve(s, l - 1, r + 1);
    }

    public String longestPalindrome(String s) {

        start = 0;
        maxLen = 0;

        for (int i = 0; i < s.length(); i++) {

            solve(s, i, i);       
            solve(s, i, i + 1);   
        }

        return s.substring(start, start + maxLen);
    }
}