class Solution:
    def maxProduct(self, nums: List[int]) -> int:
        mod = 10**5
        def maxProducts(nums):
            first = second = float('-inf')

            for num in nums:
                if abs(num) > first:
                    second = first
                    first = abs(num)
                elif abs(num) > second:
                    second = abs(num)

            return first * second
        
        return maxProducts(nums)*mod

        