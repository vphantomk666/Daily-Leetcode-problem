class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        bulbs.sort()
        res = []

        for bulb in bulbs:
            if res and res[-1] == bulb:
                res.pop()
            else:
                res.append(bulb)

        return res
            
        
            


