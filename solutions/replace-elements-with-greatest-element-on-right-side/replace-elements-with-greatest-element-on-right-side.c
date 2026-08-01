/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* replaceElements(int* arr, int arrSize, int* returnSize) {
    int n=arrSize,max;
    *returnSize = n;
    int *res = malloc(n*sizeof(int));
    max = arr[n-1];
    for(int i=n-2;i>=0;i--)
    {
        if(arr[i+1]>=max)
        {
            max = arr[i+1];
            res[i] = max;
        }
        res[i] = max;
    }
    res[n-1] = -1;
    return res;
}

