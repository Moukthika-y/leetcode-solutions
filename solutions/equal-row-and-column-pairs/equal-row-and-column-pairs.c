int equalPairs(int** grid, int gridSize, int* gridColSize) {

    int n = gridSize;
    int count = 0;

    for (int i = 0; i < n; i++) {          // each row

        for (int j = 0; j < n; j++) {      // each column

            int same = 1;

            for (int k = 0; k < n; k++) {

                if (grid[i][k] != grid[k][j]) {
                    same = 0;
                    break;
                }
            }

            if (same)
                count++;
        }
    }

    return count;
}