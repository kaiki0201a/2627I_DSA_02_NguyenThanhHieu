package BT_TH;

import java.util.*;

public class LC_802_FindEventualSafeStates {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] degree = new int[n];

        List<Integer>[] parent = new List[n];
        for (int i = 0; i < n; i++){
            parent[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++){
            for (int j: graph[i]){
                parent[j].add(i);
            }
            degree[i] = graph[i].length;
        }

        List<Integer> res = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++){
            if (degree[i] == 0) {
                queue.add(i);
                res.add(i);
            }
        }

        while (!queue.isEmpty()){
            int next = queue.poll();
            for (int i: parent[next]){
                degree[i] -= 1;

                if (degree[i] == 0){
                    queue.add(i);
                    res.add(i);
                }
            }
        }
        Collections.sort(res);

        return res;
    }
}
