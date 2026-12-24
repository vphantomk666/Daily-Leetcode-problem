class Solution:
    def bulbSwitch(self, n: int) -> int:
        # toggle = [1] * n

        # for i in range(2, n + 1):
        #     j = i - 1

        #     while j < n:
        #         toggle[j] ^= 1
        #         j += i

        # return sum(toggle)

        return isqrt(n)