/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* rowAndMaximumOnes(int** mat, int matSize, int* matColSize, int* returnSize) {
    *returnSize = 2;
    int m=matSize,n=*matColSize,c;
   int *arr = (int *)malloc(2*sizeof(int));
    arr[0] = 0;
    arr[1] = 0;
   for(int i=0;i<m;i++)
   {
    c=0;
    for(int j=0;j<n;j++)
    {
        if(mat[i][j]==1 )
            c+=1;
    }
    if(c>arr[1])
    {    
        arr[0] = i;
        arr[1] = c;
    }
   }
    return arr;
}
