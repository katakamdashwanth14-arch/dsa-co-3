public import java.util.*;

class Edge implements Comparable<Edge> {
    char source, destination;
    int weight;

    Edge(char source, char destination, int weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    @Override
    public int compareTo(Edge other) {
        return this.weight - other.weight;
    }
}

class UnionFind {
    private int[] parent;
    private int[] rank;

    public UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    public int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);

        return parent[x];
    }

    public boolean union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY)
            return false;

        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }

        return true;
    }
}

public class SmartCityKruskalMST {

    static Map<Character, Integer> zoneIndex = new HashMap<>();

    public static void main(String[] args) {

        char[] zones = {'A', 'B', 'C', 'D', 'E', 'F'};

        for (int i = 0; i < zones.length; i++) {
            zoneIndex.put(zones[i], i);
        }

        List<Edge> roads = new ArrayList<>();

        roads.add(new Edge('A', 'B', 4));
        roads.add(new Edge('A', 'C', 2));
        roads.add(new Edge('B', 'C', 1));
        roads.add(new Edge('B', 'D', 5));
        roads.add(new Edge('C', 'D', 8));
        roads.add(new Edge('C', 'E', 10));
        roads.add(new Edge('D', 'E', 2));
        roads.add(new Edge('D', 'F', 6));
        roads.add(new Edge('E', 'F', 3));

        Collections.sort(roads);

        UnionFind uf = new UnionFind(zones.length);

        List<Edge> mst = new ArrayList<>();
        int totalCost = 0;

        for (Edge road : roads) {

            int u = zoneIndex.get(road.source);
            int v = zoneIndex.get(road.destination);

            if (uf.union(u, v)) {
                mst.add(road);
                totalCost += road.weight;
            }

            if (mst.size() == zones.length - 1)
                break;
        }

        System.out.println("Minimum Spanning Tree (MST):");

        for (Edge road : mst) {
            System.out.println(
                    road.source + " - " +
                    road.destination +
                    " : Cost = " + road.weight);
        }

        System.out.println("\nTotal Construction Cost = " + totalCost);
    }
} {
    
}
