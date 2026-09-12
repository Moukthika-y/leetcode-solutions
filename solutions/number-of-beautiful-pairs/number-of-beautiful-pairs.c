int gcd(int m,int n)
{
    if(m%n==0)
        return n;
    return gcd(n,m%n);
}

int countBeautifulPairs(int* nums, int numsSize) {
    int nod,c=0,f;
    for(int i=0;i<numsSize;i++)
    {
        f=nums[i];
        while(f>=10)
            f/=10;
        for(int j=i+1;j<numsSize;j++)
        {
            if(gcd(f,nums[j]%10)==1)
                c++;
        }
    }
    return c;
}