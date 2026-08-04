/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* spiralOrder(int** matrix, int matrixSize, int* matrixColSize,
                 int* returnSize) {

    int rows = matrixSize;
    int cols = *matrixColSize;

    int* result = malloc(rows * cols * sizeof(int));

    int top = 0;
    int bottom = rows - 1;
    int left = 0;
    int right = cols - 1;

    int k = 0;

    while (top <= bottom && left <= right) {

        // 1. Left -> Right
        for (int j = left; j <= right; j++) {
            result[k++] = matrix[top][j];
        }
        top++;

        // 2. Top -> Bottom
        for (int i = top; i <= bottom; i++) {
            result[k++] = matrix[i][right];
        }
        right--;

        // 3. Right -> Left
        if (top <= bottom) {
            for (int j = right; j >= left; j--) {
                result[k++] = matrix[bottom][j];
            }
            bottom--;
        }

        // 4. Bottom -> Top
        if (left <= right) {
            for (int i = bottom; i >= top; i--) {
                result[k++] = matrix[i][left];
            }
            left++;
        }
    }

    *returnSize = k;

    return result;
}