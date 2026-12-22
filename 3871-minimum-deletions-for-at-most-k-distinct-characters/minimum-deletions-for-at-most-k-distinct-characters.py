class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        arr = [0]*26

        count = 0

        for i in range(len(s)):
            idx = ord(s[i]) - ord('a')
            if arr[idx] == 0:
                count += 1
            arr[idx] += 1
            

        if count <= k:
            return 0
        
        arr.sort()

        delete = 0

        for i in range(26):
            if count > k and arr[i] != 0:
                delete += arr[i]
                count -= 1
            
        
        return delete


        


