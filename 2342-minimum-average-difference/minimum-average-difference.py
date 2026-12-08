from itertools import accumulate
class Solution:
    def minimumAverageDifference(self, nums: list[int]) -> int:
        n = len(nums)
        prefix_sum = list(accumulate(nums))
        suffix_sum = list(accumulate(nums[::-1]))

        idx = 0
        avg = float('inf')

        for i in range(n):
            prefix_avg = prefix_sum[i] // (i + 1)
            
            suffix_count = n - i - 1
            if suffix_count > 0:
                suffix_avg = suffix_sum[suffix_count - 1] // suffix_count
            else:
                suffix_avg = 0
            
            diff = abs(prefix_avg - suffix_avg)
            if diff < avg:
                idx = i
                avg = diff

        return idx

