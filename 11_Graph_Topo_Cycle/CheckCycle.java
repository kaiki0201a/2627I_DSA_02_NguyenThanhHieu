public class CheckCycle {
    int n;
    int[] parent = new int[n];
    int[] color = new int[n];
    int[][] adj = new int[n][];

    public boolean DFS_checkCycle(int u){
        color[u] = 1;
        for (int v: adj[u]){
            if (color[v] == 0){ // Mau trang: chua duoc tham
                parent[v] = u;
                // De quy di sau hon
                if (DFS_checkCycle(v))
                    return true;
            } else if (color[v] == 1) return true;
        }

        color[u] = 2;
        return false;
    }
}
