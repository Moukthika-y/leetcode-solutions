/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* luckyNumbers(int** matrix, int matrixSize, int* matrixColSize,
                  int* returnSize) {

    int rows = matrixSize;
    int cols = *matrixColSize;

    int* result = malloc(rows * sizeof(int));
    int count = 0;

    for (int i = 0; i < rows; i++) {

        // Find minimum in this row
        int min = matrix[i][0];
        int minCol = 0;

        for (int j = 1; j < cols; j++) {
            if (matrix[i][j] < min) {
                min = matrix[i][j];
                minCol = j;
            }
        }

        // Check whether it is maximum in its column
        int isLucky = 1;

        for (int r = 0; r < rows; r++) {
            if (matrix[r][minCol] > min) {
                isLucky = 0;
                break;
            }
        }

        if (isLucky) {
            result[count++] = min;
        }
    }

    *returnSize = count;
    return result;
}