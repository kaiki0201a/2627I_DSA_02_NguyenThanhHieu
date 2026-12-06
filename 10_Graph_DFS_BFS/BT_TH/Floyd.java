package BT_TH;

// Y tuong
// Dung mang next[i][j] de luu vi tri tiep theo di tu dinh i tren duong di ngan nhat i den j.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Floyd {
    public List<Integer> tracePath(int[][] next, int i, int j){
        List<Integer> path = new ArrayList<>();
        if (i != j && next[i][j] == -1) return path; // Khong ton tai duong di

        for (int u = i; u != j; u = next[u][j])
            path.add(u);

        path.add(j);
        return path;
    }

    static void main() throws IOException {
        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        in.nextToken();
        int n =(int) in.nval;

        int[][] a = new int[n+1][n+1];  // Ma tran khoang cach
        int[][] next = new int[n+1][n+1];   // next[i][j]: dinh di ngay sau i tren duong ngan nhat i -> j

        for (int i = 1; i <= n; i++){
            Arrays.fill(a[i], Integer.MAX_VALUE); // Chua co canh
            a[i][i] = 0;
            Arrays.fill(next[i], -1);
        }

        // Khoi tao du lieu
        while (in.nextToken() != StreamTokenizer.TT_EOF) {
            int u = (int) in.nval;
            in.nextToken(); int v = (int) in.nval;
            in.nextToken(); int w = (int) in.nval;
            if (u != v && w < a[u][v]) { // canh trung thi giu canh min
                a[u][v] = w;
                next[u][v] = v;
            }
        }

        // Floyd
        for (int k = 1; k <= n; k++){
            for (int i = 1; i <= n; i++){
                for (int j = 1; j <= n; j++){
                    if (a[i][k] != Integer.MAX_VALUE && a[k][j] != Integer.MAX_VALUE
                        && a[i][k] + a[k][j] < a[i][j]){
                        a[i][j] = a[i][k] + a[k][j];
                        next[i][j] = next[i][k];    // Dinh i di tiep theo den j se bang dinh i di tiep theo den k
                    }
                }
            }
        }
    }

}
