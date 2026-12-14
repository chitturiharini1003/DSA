class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] left = new int[m][n];
        int[][] right = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    left[i][j] = (j > 0 ? left[i][j - 1] : 0) + 1;
                }
            }
            for (int j = n - 1; j >= 0; j--) {
                if (grid[i][j] == 1) {
                    right[i][j] = (j + 1 < n ? right[i][j + 1] : 0) + 1;
                }
            }
        }

        int ans = 0;

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    continue;
                }

                int maxPyramidH = 0;
                for (int d = 0; r + d < m; d++) {
                    int span = Math.min(left[r + d][c], right[r + d][c]);
                    if (span <= d) {
                        break;
                    }
                    maxPyramidH = d + 1;
                }
                if (maxPyramidH > 1) {
                    ans += maxPyramidH - 1;
                }

                int maxInvH = 0;
                for (int d = 0; r - d >= 0; d++) {
                    int span = Math.min(left[r - d][c], right[r - d][c]);
                    if (span <= d) {
                        break;
                    }
                    maxInvH = d + 1;
                }
                if (maxInvH > 1) {
                    ans += maxInvH - 1;
                }
            }
        }

        return ans;
    }
}