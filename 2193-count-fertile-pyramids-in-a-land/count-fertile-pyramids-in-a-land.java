class Solution {
    public int countPyramids(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int m = grid.length;
        int n = grid[0].length;

        int[][] left = new int[m][n];
        int[][] right = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    left[i][j] = 1 + (j > 0 ? left[i][j - 1] : 0);
                }
            }
            for (int j = n - 1; j >= 0; j--) {
                if (grid[i][j] == 1) {
                    right[i][j] = 1 + (j + 1 < n ? right[i][j + 1] : 0);
                }
            }
        }

        int totalPlots = 0;

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    continue;
                }

                // Pyramidal plot with apex at (r, c) (expanding downward)
                int pyrHeight = 0;
                while (r + pyrHeight < m
                        && c - pyrHeight >= 0
                        && c + pyrHeight < n
                        && left[r + pyrHeight][c] >= pyrHeight + 1
                        && right[r + pyrHeight][c] >= pyrHeight + 1) {
                    pyrHeight++;
                }
                if (pyrHeight >= 2) {
                    totalPlots += pyrHeight - 1;
                }

                // Inverse pyramidal plot with apex at (r, c) (expanding upward)
                int invHeight = 0;
                while (r - invHeight >= 0
                        && c - invHeight >= 0
                        && c + invHeight < n
                        && left[r - invHeight][c] >= invHeight + 1
                        && right[r - invHeight][c] >= invHeight + 1) {
                    invHeight++;
                }
                if (invHeight >= 2) {
                    totalPlots += invHeight - 1;
                }
            }
        }

        return totalPlots;
    }
}