class Solution:
    def isPrefixString(self, s: str, words: list[str]) -> bool:
        
        res = ""

        for word in words:
            if len(res) != len(s):
                res += word
            
        return res == s