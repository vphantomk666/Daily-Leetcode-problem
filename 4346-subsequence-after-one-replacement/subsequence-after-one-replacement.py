class Solution:
    def canMakeSubsequence(self, s: str, t: str) -> bool:
        i = 0
        j = 0
        m = len(s)

        for ch in t:
            if s[i] == ch:
                i+=1
            i = max(i, j+1)
            if s[j] == ch:
                j+=1
            
            if i == m or j == m:
                return True
            
        return False