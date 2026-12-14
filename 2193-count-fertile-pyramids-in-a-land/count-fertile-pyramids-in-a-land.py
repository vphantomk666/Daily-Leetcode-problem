class Solution:
    def countPyramids(self, grid: list[list[int]]) -> int:
        m = len(grid)
        n = len(grid[0])

        def solve(grid):

            dp = [row[:] for row in grid]

            count = 0

            for i in range(m-2,-1,-1):
                for j in range(1,n-1):
                    if grid[i][j] == 1:

                        left = dp[i+1][j-1]
                        mid = dp[i+1][j]
                        right = dp[i+1][j+1]

                        dp[i][j] = 1 + min(left, mid, right)

                        count += dp[i][j] - 1

            return count

        normal = solve(grid)
        inverse = solve(grid[::-1])

        return normal + inverse