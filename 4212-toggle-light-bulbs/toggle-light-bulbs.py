class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        mp = defaultdict(int)

        for bulb in bulbs:
            mp[bulb] ^= 1

        return sorted(b for b in mp if mp[b])