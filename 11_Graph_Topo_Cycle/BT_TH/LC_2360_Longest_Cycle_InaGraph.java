package BT_TH;

import java.util.ArrayList;
import java.util.List;

public class LC_2360_Longest_Cycle_InaGraph {
    int res = -1;

    public int longestCycle(int[] edges) {
        int n = edges.length;
        int[] color = new int[n];
        List<Integer>[] adj = new List[n];
        for (int i = 0; i < n; i++)
            adj[i] = new ArrayList<>();

        for (int i = 0; i < n; i++){
            if (edges[i] != -1)
                adj[edges[i]].add(i);
        }

        for (int i = 0; i < n; i++){
            if (color[i] == 0){
                DFS(i, color, adj, 1);
            }
        }

        return res;
    }
    // Cach 1: Kiem tra canh nguoc bang color
    public boolean DFS(int u, int[] color, List<Integer>[] adj, int count){
        color[u] = 1;   // Dang tham
        for (int v: adj[u]){
            if (color[v] == 0){
                if (DFS(v, color, adj, count + 1))
                    return true;
            } else if (color[v] == 1){
                res = Math.max(res, count);
                return true;
            }
        }
        color[u] = 2;
        return false;
    }
}
