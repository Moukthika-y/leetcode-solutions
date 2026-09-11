bool checkXMatrix(int** grid, int gridSize, int* gridColSize) {
    
    int n = gridSize;

    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {

            // Cell belongs to X
            if (i == j || i + j == n - 1) {
                
                // X cells must be non-zero
                if (grid[i][j] == 0)
                    return false;
            
            } else {
                
                // Non-X cells must be zero
                if (grid[i][j] != 0)
                    return false;
            }
        }
    }

    return true;
}