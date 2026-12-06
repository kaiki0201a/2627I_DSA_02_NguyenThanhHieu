package BT_TH;

import edu.princeton.cs.algs4.In;

import java.util.*;

public class Dijkstra_Shortest_Reach_2 {
    public static List<Integer> shortestReach(int n, List<List<Integer>> edges, int s) {
        // Write your code here
        int[] D = new int[n+1]; // Luu do dai duong di ngan nhat
        int[] P = new int[n+1]; // Luu vet

        Map<Integer, Boolean> map1 = new HashMap<>();
        map1.put(s, true);

        Map<Integer, Boolean> map2 = new HashMap<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();


        List<List<int[]>> weight= new ArrayList<>();
        weight.add(new ArrayList<>()); // them vao de du n + 1

        // 1. Khoi tao
        for (int i = 1; i < n + 1; i++){
            D[i] = Integer.MAX_VALUE;
            P[i] = s;

            if (i != s){
                map2.put(i, true);
            }
            weight.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.size(); i++){
            int start = edges.get(i).get(0);
            int end = edges.get(i).get(1);
            int val = edges.get(i).get(2);

            if (start == s){
                D[end] = Math.min(D[end], val);
            } else if (end == s){
                D[start] = Math.min(D[start], val);
            }

            weight.get(start).add(new int[]{end, val}); // them vao mang mot mang gom 2 phan tu
            weight.get(end).add(new int[]{start, val});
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

            if (ind_min == -1)
                break;

            // Them be nhat vao map1
            map1.put(ind_min, true);
            map2.remove(ind_min);

            // Cap nhat nhan
            for (int i = 0; i < weight.get(ind_min).size(); i++){
                int end = weight.get(ind_min).get(i)[0];
                int val = weight.get(ind_min).get(i)[1];

                if (D[end] > D[ind_min] + val){
                    D[end] = D[ind_min] + val;
                    P[end] = ind_min;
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
