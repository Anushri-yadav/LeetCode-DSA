class Solution {
    public boolean checkValidGrid(int[][] grid) {
        int n = grid.length;
        
        if (grid[0][0] != 0) return false;

        boolean flag = false;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == n * n - 1) continue;

                int k = 0;
                int row = i;
                int col = j;

                while (row >= 0) { // up
                    if (k == 2) {
                        if ((col > 0 && grid[row][col-1] == grid[i][j]+1) ||
                            (col < n-1 && grid[row][col+1] == grid[i][j]+1))
                            flag = true;
                        break;
                    }
                    row--;
                    k++;
                }

                k = 0;
                row = i;
                col = j;

                while (row < n) { // down
                    if (k == 2) {
                        if ((col > 0 && grid[row][col-1] == grid[i][j]+1) ||
                            (col < n-1 && grid[row][col+1] == grid[i][j]+1))
                            flag = true;
                        break;
                    }
                    row++;
                    k++;
                }

                k = 0;
                row = i;
                col = j;

                while (col >= 0) { // left
                    if (k == 2) {
                        if ((row > 0 && grid[row-1][col] == grid[i][j]+1) ||
                            (row < n-1 && grid[row+1][col] == grid[i][j]+1))
                            flag = true;
                        break;
                    }
                    col--;
                    k++;
                }

                k = 0;
                row = i;
                col = j;

                while (col < n) { // right
                    if (k == 2) {
                        if ((row > 0 && grid[row-1][col] == grid[i][j]+1) ||
                            (row < n-1 && grid[row+1][col] == grid[i][j]+1))
                            flag = true;
                        break;
                    }
                    col++;
                    k++;
                }

                if (!flag) return false;
                flag = false;
            }
        }

        return true;
    }
}