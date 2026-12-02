package BT_TH;
// DFS algorithm in Java

import java.util.*;
public class W13_25020153 {
    public static void check(List<List<Integer>> matrix, int i, int j, int[] arr){
        if (i < 0 || i >= matrix.size()
            || j < 0 || j >= matrix.get(0).size()
            || matrix.get(i).get(j) == 0
        )
            return;

        arr[0]++;
        matrix.get(i).set(j, 0);

        check(matrix, i - 1, j - 1, arr);
        check(matrix, i - 1, j, arr);
        check(matrix, i - 1, j + 1, arr);
        check(matrix, i, j + 1, arr);
        check(matrix, i, j - 1, arr);
        check(matrix, i + 1, j -1, arr);
        check(matrix, i + 1, j, arr);
        check(matrix, i + 1, j + 1, arr);

    }

    public static int connectedCell(List<List<Integer>> matrix) {
        int n = matrix.size();
        int m = matrix.get(0).size();
        int res = 0;

        // Write your code here
        for (int i = 0; i < n; i++){
            for (int j = 0; j < m; j++){
                if (matrix.get(i).get(j) == 1){ // Day la mot thanh phan lien thong moi
                    int[] arr = new int[]{1};
                    check(matrix, i, j, arr);
                    res = Math.max(res, arr[0]);
                }
            }

        }

        return res;
    }
}
