/**
 * Return an array of arrays of size *returnSize.
 * The sizes of the arrays are returned as *returnColumnSizes array.
 * Note: Both returned array and *columnSizes array must be malloced, assume caller calls free().
 */
int** onesMinusZeros(int** grid, int gridSize, int* gridColSize,
                     int* returnSize, int** returnColumnSizes) {

    int m = gridSize;
    int n = *gridColSize;

    int rowOnes[m];
    int colOnes[n];

    // Initialize
    for (int i = 0; i < m; i++)
        rowOnes[i] = 0;

    for (int j = 0; j < n; j++)
        colOnes[j] = 0;

    // Count 1s in every row and column
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            if (grid[i][j] == 1) {
                rowOnes[i]++;
                colOnes[j]++;
            }
        }
    }

    // Create answer matrix
    int** diff = malloc(m * sizeof(int*));

    *returnSize = m;
    *returnColumnSizes = malloc(m * sizeof(int));

    for (int i = 0; i < m; i++) {
        diff[i] = malloc(n * sizeof(int));
        (*returnColumnSizes)[i] = n;
    }

    // Calculate difference
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {

            int rowZeros = n - rowOnes[i];
            int colZeros = m - colOnes[j];

            diff[i][j] = rowOnes[i] + colOnes[j]
                       - rowZeros - colZeros;
        }
    }

    return diff;
}