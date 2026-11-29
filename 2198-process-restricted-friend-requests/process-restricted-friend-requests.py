
class Solution:
    def friendRequests(self, n: int, restrictions: list[list[int]], requests: list[list[int]]) -> list[bool]:

        parent = list(range(n))
        rank = [0] * n

        def find(i):
            if i == parent[i]:
                return i

            parent[i] = find(parent[i])
            return parent[i]

        def union(x, y):

            x_parent = find(x)
            y_parent = find(y)

            if x_parent == y_parent:
                return

            if rank[x_parent] > rank[y_parent]:
                parent[y_parent] = x_parent

            elif rank[x_parent] < rank[y_parent]:
                parent[x_parent] = y_parent

            else:
                parent[x_parent] = y_parent
                rank[y_parent] += 1

        result = []

        for u, v in requests:

            root_u = find(u)
            root_v = find(v)

            canbefriends = True

            if root_u != root_v:

                for x, y in restrictions:

                    root_x = find(x)
                    root_y = find(y)

                    if ((root_x == root_u and root_y == root_v) or
                        (root_x == root_v and root_y == root_u)):

                        canbefriends = False
                        break

            if canbefriends:
                union(u, v)

            result.append(canbefriends)

        return result
