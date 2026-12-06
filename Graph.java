import java.util.*;
public class Graph {
    public int vertices;
    public ArrayList<ArrayList<Integer>> adj;

    public Graph(int vertices) {
        this.vertices = vertices;
        adj = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            adj.add(new ArrayList<>());
        }
    }
    public void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }
    public void generateRandomEdges() {
        Random rand = new Random();
        for (int i = 0; i < vertices; i++) {
            int neighbor = rand.nextInt(vertices);
            if (neighbor != i) {
                addEdge(i, neighbor);
            }
        }
    }
}