/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* constructRectangle(int area, int* returnSize) {
    *returnSize = 2;
    int *arr = (int * )malloc(2 * sizeof(int));
    arr[0]=area;
    arr[1]=1;
    for(int i =1;i*i<=area;i++)
    {
        if(area%i==0 && (area/i -i)<(arr[0]-arr[1]))
        {
            arr[0] = area/i;
            arr[1] = i;
        }
    }
    return arr;
}