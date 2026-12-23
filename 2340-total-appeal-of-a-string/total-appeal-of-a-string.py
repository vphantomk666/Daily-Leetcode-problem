class Solution:
    def appealSum(self, s: str) -> int:
        n = len(s)
        last = {}
        res = 0

        for i, ch in enumerate(s):
            res += (i - last.get(ch, -1)) * (n - i)
            last[ch] = i

        return res