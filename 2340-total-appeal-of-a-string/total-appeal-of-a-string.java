class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        Arrays.fill(last, -1);

        long res = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            res += (long) (i - last[ch]) * (n - i);

            last[ch] = i;
        }

        return res;
    }
}