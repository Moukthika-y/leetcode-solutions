
bool threeConsecutiveOdds(int* a, int arrSize) {
    int n = arrSize;
    for(int i=0;i<n;i++)
    {
        if((i+1<n && i+2<n)&&((a[i]&1)&&(a[i+1]&1)&&(a[i+2]&1)))
            return true;
    }
    return false;
}
