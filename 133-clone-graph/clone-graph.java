class Solution {

    private void dfs(Node node, Node new_Node,
                     HashMap<Node, Node> map) {

        for (Node neighbor : node.neighbors) {

            if (!map.containsKey(neighbor)) {

                Node clone = new Node(neighbor.val);

                map.put(neighbor, clone);

                dfs(neighbor, clone, map);
            }

            new_Node.neighbors.add(map.get(neighbor));
        }
    }

    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }

        Node cloneNode = new Node(node.val);

        HashMap<Node, Node> map = new HashMap<>();

        map.put(node, cloneNode);

        dfs(node, cloneNode, map);

        return cloneNode;
    }
}