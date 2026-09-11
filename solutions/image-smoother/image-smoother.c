/**
 * Return a 2D array of integers and its dimensions.
 */
int** imageSmoother(int** img, int imgSize, int* imgColSize,
                    int* returnSize, int** returnColumnSizes) {
    
    int m = imgSize;
    int n = imgColSize[0];

    // Create result matrix
    int** result = malloc(m * sizeof(int*));

    *returnSize = m;
    *returnColumnSizes = malloc(m * sizeof(int));

    for (int i = 0; i < m; i++) {
        result[i] = malloc(n * sizeof(int));
        (*returnColumnSizes)[i] = n;
    }

    // Process every cell
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {

            int sum = 0;
            int count = 0;

            // Check 3 rows × 3 columns around (i,j)
            for (int x = i - 1; x <= i + 1; x++) {
                for (int y = j - 1; y <= j + 1; y++) {

                    // Check whether neighbor is inside matrix
                    if (x >= 0 && x < m && y >= 0 && y < n) {
                        sum += img[x][y];
                        count++;
                    }
                }
            }

            result[i][j] = sum / count;
        }
    }

    return result;
}