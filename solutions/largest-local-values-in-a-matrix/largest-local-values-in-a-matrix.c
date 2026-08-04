/**
 * Return an array of arrays of size *returnSize.
 * The sizes of the arrays are returned as *returnColumnSizes array.
 * Note: Both returned array and *columnSizes array must be malloced, assume caller calls free().
 */
int** largestLocal(int** grid, int gridSize, int* gridColSize,
                   int* returnSize, int** returnColumnSizes) {

    int n = gridSize;

    // Result is (n-2) x (n-2)
    int** result = malloc((n - 2) * sizeof(int*));

    *returnSize = n - 2;
    *returnColumnSizes = malloc((n - 2) * sizeof(int));

    for (int i = 0; i < n - 2; i++) {

        result[i] = malloc((n - 2) * sizeof(int));
        (*returnColumnSizes)[i] = n - 2;

        for (int j = 0; j < n - 2; j++) {

            int max = 0;

            // Check the 3 x 3 submatrix
            for (int x = i; x < i + 3; x++) {
                for (int y = j; y < j + 3; y++) {

                    if (grid[x][y] > max)
                        max = grid[x][y];
                }
            }

            result[i][j] = max;
        }
    }

    return result;
}
    
