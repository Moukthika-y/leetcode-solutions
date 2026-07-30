/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* numOfBurgers(int t, int c, int* r) {
    int x=(t-2*c),y=(4*c-t);
    *r=2;
    int *arr = (int *)malloc(2*sizeof(int));

    arr[0] = x/2;
    arr[1] = y/2;
    if(x%2!=0 || y%2!=0 ||x<0 || y<0 )
    {
        *r=0;
        return NULL;
    }
    else
        return arr;
}