package BT_TH;

public class LC_1559_DetectCyclesIn2DGrid {
    public boolean containsCycle(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] check = new int[m][n];

        for (int i = 0; i < m; i++){
            for (int j = 0; j < n; j++){
                if (check[i][j] == 0){
                    int[] count = new int[]{0};
                    if (DFS(i, j, grid, check, count, m, n))
                        return true;
                }
            }
        }

        return false;
    }
    public boolean DFS(int i, int j, char[][] grid, int[][] check, int[] count, int m, int n){
        check[i][j] = 1;
        if (i - 1 >= 0 && check[i-1][j] == 0 && Character.compare(grid[i][j], grid[i-1][j]) == 0){
            count[0] += 1;
            DFS(i-1, j, grid, check, count, m, n);
        } else if (i - 1 >= 0 && check[i-1][j] == 1 && Character.compare(grid[i][j], grid[i-1][j]) == 0){
            if (count[0] >= 4)
                return true;
        }
        if (i + 1 < m && check[i+1][j] == 0&& Character.compare(grid[i][j], grid[i+1][j]) == 0){
            count[0] += 1;
            DFS(i + 1, j, grid, check, count, m, n);
        } else if (i + 1 < m && check[i+1][j] == 1 && Character.compare(grid[i][j], grid[i+1][j]) == 0){
            if (count[0] >= 4)
                return true;
        }
        if (j - 1 >= 0 && check[i][j - 1] == 0 && Character.compare(grid[i][j], grid[i][j-1]) == 0){
            count[0] += 1;
            DFS(i, j - 1, grid, check, count, m, n);
        } else if (j - 1 >= 0 && check[i][j - 1] == 1 && Character.compare(grid[i][j], grid[i][j-1]) == 0){
            if (count[0] >= 4)
                return true;
        }
        if (j + 1 < n && check[i][j+1] == 0 && Character.compare(grid[i][j], grid[i][j+1]) == 0){
            count[0] += 1;
            DFS(i, j+1, grid, check, count, m, n);
        } else if (j + 1 < n  && check[i][j+1] == 1 && Character.compare(grid[i][j], grid[i][j+1]) == 0){
            if (count[0] >= 4)
                return true;
        }

        check[i][j] = 2;
        return false;
    }
}
