import java.util.*;

class Node {
    public int val;
    public List<Node> neighbors;

    public Node() {
        val = 0;
        neighbors = new ArrayList<>();
    }

    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<>();
    }
}

public class CloneGraph {

    static Map<Node, Node> map = new HashMap<>();

    public static Node cloneGraph(Node node) {
        if (node == null) return null;

        if (map.containsKey(node)) {
            return map.get(node);
        }

        Node clone = new Node(node.val);
        map.put(node, clone);

        for (Node n : node.neighbors) {
            clone.neighbors.add(cloneGraph(n));
        }

        return clone;
    }

    // Helper to print graph (BFS)
    public static void printGraph(Node node) {
        if (node == null) {
            System.out.println("[]");
            return;
        }

        Set<Node> visited = new HashSet<>();
        Queue<Node> q = new LinkedList<>();
        q.add(node);
        visited.add(node);

        while (!q.isEmpty()) {
            Node curr = q.poll();
            System.out.print(curr.val + ": ");

            for (Node nei : curr.neighbors) {
                System.out.print(nei.val + " ");
                if (!visited.contains(nei)) {
                    visited.add(nei);
                    q.add(nei);
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt(); // number of nodes

            if (n == 0) {
                System.out.println("[]");
                return;
            }

            List<List<Integer>> adj = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                int k = sc.nextInt(); // number of neighbors
                List<Integer> list = new ArrayList<>();
                for (int j = 0; j < k; j++) {
                    list.add(sc.nextInt());
                }
                adj.add(list);
            }

            // Create nodes
            Node[] nodes = new Node[n + 1];
            for (int i = 1; i <= n; i++) {
                nodes[i] = new Node(i);
            }

            // Build graph
            for (int i = 0; i < n; i++) {
                for (int nei : adj.get(i)) {
                    nodes[i + 1].neighbors.add(nodes[nei]);
                }
            }

            Node cloned = cloneGraph(nodes[1]);

            printGraph(cloned);
        }
    }
}