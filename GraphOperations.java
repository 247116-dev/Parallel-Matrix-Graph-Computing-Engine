import java.util.*;
import java.util.concurrent.*;
public class GraphOperations {
    public static int bfsSequential(Graph g, int start) {
        boolean[] visited = new boolean[g.vertices];
        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.add(start);
        int count = 0;

        while (!queue.isEmpty()) {
            int node = queue.poll();
            count++;
            for (int neighbor : g.adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        return count;
    }
    public static int bfsParallel(Graph g, int start, int numThreads) throws Exception {
        boolean[] visited = new boolean[g.vertices];
        ConcurrentLinkedQueue<Integer> queue = new ConcurrentLinkedQueue<>();
        visited[start] = true;
        queue.add(start);
        int count = 0;

        ExecutorService pool = Executors.newFixedThreadPool(numThreads);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            count += levelSize;
            List<Callable<Void>> tasks = new ArrayList<>();

            for (int i = 0; i < levelSize; i++) {
                int node = queue.poll();
                tasks.add(() -> {
                    for (int neighbor : g.adj.get(node)) {
                        synchronized (visited) {
                            if (!visited[neighbor]) {
                                visited[neighbor] = true;
                                queue.add(neighbor);
                            }
                        }
                    }
                    return null;
                });
            }
            pool.invokeAll(tasks);
        }
        pool.shutdown();
        return count;
    }
}