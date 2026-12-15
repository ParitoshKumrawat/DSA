class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    // Find bottom-right corner
                    int row = i;
                    int col = j;

                    while (row + 1 < m && land[row + 1][j] == 1) {
                        row++;
                    }

                    while (col + 1 < n && land[i][col + 1] == 1) {
                        col++;
                    }

                    result.add(new int[]{i, j, row, col});

                    // Mark the entire farmland as visited
                    for (int r = i; r <= row; r++) {
                        for (int c = j; c <= col; c++) {
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}