package BT_TH;
import java.io.*;
import java.util.*;

class Result {

    /*
     * Complete the 'prims' function below.
     *
     * Returns the total weight of the minimum spanning tree.
     * Parameters:
     *  1. INTEGER n          - number of nodes (1..n)
     *  2. 2D list edges      - each edge is [u, v, weight]
     *  3. INTEGER start      - starting node
     */
    public static int prims(int n, List<List<Integer>> edges, int start) {
        // Build adjacency list
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (List<Integer> e : edges) {
            int u = e.get(0), v = e.get(1), w = e.get(2);
            adj.get(u).add(new int[]{v, w});
            adj.get(v).add(new int[]{u, w});
        }

        boolean[] visited = new boolean[n + 1];
        // Priority queue ordered by edge weight: {node, weight}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[]{start, 0});

        int total = 0;
        int count = 0;

        while (!pq.isEmpty() && count < n) {
            int[] cur = pq.poll();
            int node = cur[0];
            if (visited[node]) continue;

            visited[node] = true;
            total += cur[1];
            count++;

            for (int[] next : adj.get(node)) {
                if (!visited[next[0]]) {
                    pq.offer(next);
                }
            }
        }

        return total;
    }
}

class HR_Prim_Special_Subtree {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");
        int n = Integer.parseInt(firstMultipleInput[0]);
        int m = Integer.parseInt(firstMultipleInput[1]);

        List<List<Integer>> edges = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            String[] parts = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");
            List<Integer> edge = new ArrayList<>();
            for (String p : parts) {
                edge.add(Integer.parseInt(p));
            }
            edges.add(edge);
        }

        int start = Integer.parseInt(bufferedReader.readLine().trim());

        int result = Result.prims(n, edges, start);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
