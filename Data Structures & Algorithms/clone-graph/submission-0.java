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
            HashMap<Node,Node> visit = new HashMap<>();

    public Node cloneGraph(Node node) {
        if(node == null){
            return node;
        }
        if(visit.containsKey(node)){
            return visit.get(node);
        }
Node clonegraph = new Node(node.val,new ArrayList());

        visit.put(node,clonegraph);

for(Node n : node.neighbors){
    clonegraph.neighbors.add(cloneGraph(n));
}
return clonegraph;

    }
}