int cmp(const void *a, const void *b) {
    return (*(int *)a - *(int *)b);
}


int deleteGreatestValue(int** grid, int gridSize, int* gridColSize) {
    int m=gridSize,n=*gridColSize,sum=0;

    for (int i = 0; i < m; i++) {
        qsort(grid[i], n, sizeof(int), cmp);
    }

    while(n!=0)
    {
        int maxOfRows = INT_MIN;

        for (int i = 0; i < m; i++) {
            if(grid[i][n-1]>maxOfRows)
                maxOfRows = grid[i][n-1];
        }
        sum+=maxOfRows;
        n--; 
    }
    return sum;
}