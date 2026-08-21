/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int len(int n)
{
    if (n<0)
    {
        n*=-1;
        return floor(log10(n))+2;
    }
    if(n==0)
        return 1;
    return floor(log10(n))+1;
}

int* findColumnWidth(int** grid, int m, int* n, int* returnSize) {
    *returnSize = *n;
    int l;
    int* ans = (int *)malloc((*n)*sizeof(int));
    for(int j=0;j<*n;j++)
    {
        int max = INT_MIN;
        for(int i=0;i<m;i++)
        {
            l = len(grid[i][j]);
            if(l>max)
                max = l;
        }
        ans[j]=max;
    }
    return ans;
}