int alternateDigitSum(int n) {
    int nod = (int)log10(n)+1,sum=0,rem;

    if(nod & 1)
    {
        for(int i=0;i<nod;i++)
        {
            rem = n%10;
            if((i&1)==0)
                sum+=rem;
            else
                sum-=rem;
            n/=10;
        }
    }
    else
    {
        for(int i=0;i<nod;i++)
        {
            rem = n%10;
            if(i&1)
                sum+=rem;
            else
                sum-=rem;
            n/=10;
        }
    }
    return sum;
}