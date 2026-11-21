class Solution {
    public int[][] resultGrid(int[][] image, int threshold) {
        int m = image.length;
        int n = image[0].length;
        
        int[][] sumGrid = new int[m][n];
        int[][] countGrid = new int[m][n];
        
        // Check every possible top-left corner (i, j) of a 3x3 subgrid
        for (int i = 0; i <= m - 3; i++) {
            for (int j = 0; j <= n - 3; j++) {
                if (isValidRegion(image, i, j, threshold)) {
                    int avg = getSubgridAverage(image, i, j);
                    
                    // Add this region's floor average to all 9 cells in the subgrid
                    for (int r = i; r < i + 3; r++) {
                        for (int c = j; c < j + 3; c++) {
                            sumGrid[r][c] += avg;
                            countGrid[r][c]++;
                        }
                    }
                }
            }
        }
        
        int[][] result = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (countGrid[i][j] > 0) {
                    result[i][j] = sumGrid[i][j] / countGrid[i][j];
                } else {
                    result[i][j] = image[i][j];
                }
            }
        }
        
        return result;
    }
    
    private boolean isValidRegion(int[][] image, int startRow, int startCol, int threshold) {
        for (int r = startRow; r < startRow + 3; r++) {
            for (int c = startCol; c < startCol + 3; c++) {
                // Check right neighbor within the 3x3 bounds
                if (c + 1 < startCol + 3 && Math.abs(image[r][c] - image[r][c + 1]) > threshold) {
                    return false;
                }
                // Check bottom neighbor within the 3x3 bounds
                if (r + 1 < startRow + 3 && Math.abs(image[r][c] - image[r + 1][c]) > threshold) {
                    return false;
                }
            }
        }
        return true;
    }
    
    private int getSubgridAverage(int[][] image, int startRow, int startCol) {
        int sum = 0;
        for (int r = startRow; r < startRow + 3; r++) {
            for (int c = startCol; c < startCol + 3; c++) {
                sum += image[r][c];
            }
        }
        return sum / 9;
    }
}
