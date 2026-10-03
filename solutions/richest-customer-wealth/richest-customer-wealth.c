int maximumWealth(int** accounts, int m, int* n) {
    int cols = *n,sum,max=0;
    for(int i=0;i<m;i++)
    {
        sum =0;
        for(int j=0;j<cols;j++)
        {
            sum+=accounts[i][j];
        }
        if(sum>max)
            max=sum;
    }
    return max;
}