int smallestEqual(int* nums, int n) {
    int f=0,i;
    for(i=0;i<n;i++)
    {
        if(i % 10==nums[i])
        {
            f=1;
            break;
        }
    }
    if(f==1)
        return i;
    else
        return -1;
}