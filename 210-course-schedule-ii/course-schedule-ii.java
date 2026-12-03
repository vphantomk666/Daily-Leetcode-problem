class Solution {

    private int[] toposort(
        HashMap<Integer, List<Integer>> adj,
        int size,
        List<Integer> indegree
    ) {

        Queue<Integer> que = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        int cnt = 0;

        for (int i = 0; i < size; i++) {
            if (indegree.get(i) == 0) {
                que.offer(i);
            }
        }

        while (!que.isEmpty()) {

            int u = que.poll();
            cnt++;
            result.add(u);

            for (int v : adj.getOrDefault(u, new ArrayList<>())) {

                indegree.set(v, indegree.get(v) - 1);

                if (indegree.get(v) == 0) {
                    que.offer(v);
                }
            }
        }

        if (cnt == size) {
            return result.stream().mapToInt(Integer::intValue).toArray();
        }

        return new int[0];
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        HashMap<Integer, List<Integer>> adj = new HashMap<>();

        List<Integer> indegree = new ArrayList<>(
            Collections.nCopies(numCourses, 0)
        );

        for (int[] pair : prerequisites) {

            int a = pair[0];
            int b = pair[1];

            adj.computeIfAbsent(b, k -> new ArrayList<>()).add(a);

            indegree.set(a, indegree.get(a) + 1);
        }

        return toposort(adj, numCourses, indegree);
    }
}