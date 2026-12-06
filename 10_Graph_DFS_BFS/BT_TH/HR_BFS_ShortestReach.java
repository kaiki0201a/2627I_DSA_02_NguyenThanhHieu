package BT_TH;
// y tuong: dung BFS-Queue de tinh min reach

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class HR_BFS_ShortestReach {
    public static List<Integer> bfs(int n, int m, List<List<Integer>> edges, int s) {
        // Write your code here
        /*
        n: number of nodes
        m: number of edges
        s: start
         */
        List<Integer>[] dList = new List[n+1];
        for (int j = 1; j <= n; j++)
            dList[j] = new ArrayList<>();

        for (int i = 0; i < m; i++){
            int a = edges.get(i).get(0);
            int b = edges.get(i).get(1);

            dList[a].add(b);
            dList[b].add(a);
        }


        Queue<Integer> qe = new LinkedList<>();
        qe.add(s);

        boolean[] visit = new boolean[n+1]; // mac dinh se la false

        int[] level = new int[n+1];
        for (int i = 1; i <= n; i++){
            level[i] = -1;
        }
        level[s] = 0;
        while (!qe.isEmpty()){
            int next = qe.poll();
            for (int con : dList[next]){
                if (!visit[con]){
                    visit[con] = true;
                    qe.add(con);
                    level[con] = level[next] + 1;
                }
            }
        }

        List<Integer> real = new ArrayList<>();
        for (int i = 1; i <= n; i++){
            if (i != s) {
                level[i] = (level[i] != -1) ? level[i]*6 : -1;
                real.add(level[i]);
            }
        }

        return real;
    }
}
