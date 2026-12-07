package BT_TH;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class GG_Directed_Graph_Cycle {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        int[] color = new int[n];
        int[] parent = new int[n];

        for (int i = 0; i < n; i++){
            if (color[i] == 0){
                if (DFS(i, color, parent, adj))
                    return true;
            }
        }
        return false;
    }

    // Cach 1: Kiem tra canh nguoc bang color
    public boolean DFS(int u, int[] color,int[] parent, ArrayList<ArrayList<Integer>> adj){
        color[u] = 1;   // Dang tham
        for (int v: adj.get(u)){
            if (color[v] == 0){
                parent[v] = u;
                if (DFS(v, color, parent, adj));
            } else if (color[v] == 1){
                return true;
            }
        }
        color[u] = 2;
        return false;
    }

    // Cach 2: Kahn - BFS
    public boolean BFS(int n, ArrayList<ArrayList<Integer>> adj){
        Queue<Integer> queue = new LinkedList<>();
        int[] degree = new int[n];

        for (int i = 0; i < n; i++){
            for (int j: adj.get(i)){
                degree[j] += 1;
            }
        }

        for (int i = 0; i < n; i++){
            if (degree[i] == 0)
                queue.add(i);
        }

        int count = 0;
        while (!queue.isEmpty()){
            int next = queue.poll();
            count++;
            for (int i: adj.get(next)){
                degree[i]--;
                if (degree[i] == 0)
                    queue.add(i);
            }
        }

        return count == n;
    }
}
