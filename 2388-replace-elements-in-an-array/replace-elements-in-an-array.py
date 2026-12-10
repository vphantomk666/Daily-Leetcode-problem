class Solution:
    def arrayChange(self, nums: list[int], operations: list[list[int]]) -> list[int]:
        pos = {value:i for i, value in enumerate(nums)}

        for a, b in operations:
            i = pos.pop(a)
            nums[i] = b
            pos[b] = i
           
            
        return nums
