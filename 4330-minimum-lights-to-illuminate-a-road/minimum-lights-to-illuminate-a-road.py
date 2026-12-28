class Solution:
    def minLights(self, lights: list[int]) -> int:
        count = 0
        n = len(lights)
        diff = [0]*len(lights)
        for i, v in enumerate(lights):
            
            if lights[i] > 0:
                l = max(0, i - v)
                r = min(n - 1, i + v)

                diff[l] += 1
                if r+1 < len(lights):
                    diff[r+1] -= 1
        
        currsum = 0
        result = 0


        for i in range(len(lights)):
            currsum += diff[i]

            if currsum == 0:
                result += 1
                currsum += 1

                r = min(n - 1, i + 2)

                if r+1 < n:
                    diff[r+1] -= 1
                

        return result