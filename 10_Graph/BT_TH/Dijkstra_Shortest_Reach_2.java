package BT_TH;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Dijkstra_Shortest_Reach_2 {
    public static List<Integer> shortestReach(int n, List<List<Integer>> edges, int s) {
        // Write your code here
        int[] D = new int[n+1]; // Luu do dai duong di ngan nhat
        int[] P = new int[n+1]; // Luu vet

        Map<Integer, Boolean> map1 = new HashMap<>();
        map1.put(s, true);

        Map<Integer, Boolean> map2 = new HashMap<>();
        int[][] weight = new int[n+1][n+1];

        // 1. Khoi tao
        for (int i = 1; i < n + 1; i++){
            D[i] = Integer.MAX_VALUE;
            P[i] = s;

            if (i != s){
                map2.put(i, true);
            }
        }

        for (int i = 0; i < edges.size(); i++){
            for (int j = 0; j < 3; j++){
                int start = edges.get(i).get(0);
                int end = edges.get(i).get(1);
                int val = edges.get(i).get(2);

                if (start == s){
                    D[end] = Math.min(D[end], val);
                } else if (end == s){
                    D[start] = Math.min(D[start], val);
                }

                if (weight[start][end] == 0){
                    weight[start][end] = val;
                } else {
                    weight[start][end] = Math.min(weight[start][end], val);
                }

                if (weight[end][start] == 0){
                    weight[end][start] = val;
                } else {
                    weight[end][start] = Math.min(weight[end][start], val);
                }
            }
        }

        while (!map2.isEmpty()){
            // Tim be nhat trong map2
            int minn = Integer.MAX_VALUE;
            int ind_min = -1;
            for (int i = 1; i < n + 1; i++){
                if (map2.containsKey(i)){
                    if (D[i] < minn){
                        minn = D[i];
                        ind_min = i;
                    }
                }
            }

            // Them be nhat vao map1
            map1.put(ind_min, true);
            map2.remove(ind_min);

            // Cap nhat nhan
            for (int i = 1; i < n + 1; i++){
                if (D[i] > D[ind_min] + weight[ind_min][i]){
                    D[i] = D[ind_min] + weight[ind_min][i];
                    P[i] = ind_min;
                }
            }
        }

        List<Integer> res = new ArrayList<>();
        for (int i = 1; i < n + 1; i++){
            if (i != s){
                int ans = (D[i] != Integer.MAX_VALUE) ? D[i] : -1;
                res.add(ans);
            }
        }

        return res;
    }
}
