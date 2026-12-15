/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    Map<Node, Node> map = new HashMap<>();
    public Node cloneGraph(Node node) {
        if(node==null){
            return null;
        }
        Deque<Node> queue = new ArrayDeque<>();
        queue.addFirst(node);
        while (!queue.isEmpty()) {
            Node n = queue.removeLast();
            Node clone = new Node(n.val);
            map.put(n, clone);
            // for (Node neighbour : n.neighbors) {
            //     if (!map.containsKey(neighbour)) {
            //         queue.addFirst(neighbour);
            //     } else {
            //         clone.neighbors.add(map.get(neighbour));
            //         map.get(neighbour).neighbors.add(clone);
            //     }
            // }
        }
        return map.get(node);
    }

}