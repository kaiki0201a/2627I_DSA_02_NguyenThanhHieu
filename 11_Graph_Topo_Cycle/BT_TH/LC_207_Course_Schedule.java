package BT_TH;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LC_207_Course_Schedule {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] color = new int[numCourses];
        int[] parent = new int[numCourses];
        Arrays.fill(parent, -1);

        List<Integer>[] Adj = new List[numCourses];
        for (int m = 0; m < numCourses; m++){
            Adj[m] = new ArrayList<>();
        }

        for (int i = 0; i < prerequisites.length; i++){
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];

            Adj[u].add(v);
        }

        for (int i = 0; i < numCourses; i++){
            if (color[i] == 0){
                if (DFS_checkCycle(i, color, parent, Adj))
                    return false;
            }
        }
        return true;
    }

    public boolean DFS_checkCycle(int u, int[] color, int[] parent, List<Integer>[] Adj){
        color[u] = 1;
        for (int v: Adj[u]){
            if (color[v] == 0){ // Mau trang: chua duoc tham
                parent[v] = u;
                // De quy di sau hon
                if (DFS_checkCycle(v, color, parent, Adj))
                    return true;
            } else if (color[v] == 1) return true;
        }

        color[u] = 2;
        return false;
    }
}
