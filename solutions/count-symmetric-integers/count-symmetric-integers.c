int nod(int n)
{
    return (int)log10(n)+1;
}

int sod(int n)
{
    int sum=0,rem;
    while(n!=0)
    {
        rem=n%10;
        sum+=rem;
        n/=10;
    }
    return sum;
}

int countSymmetricIntegers(int low, int high) {
    int c=0,dig;

    for(int i=low;i<=high;i++)
    {
        if(nod(i)&1)
            continue;
        dig = pow(10,nod(i)/2);
        if(sod(i/dig)==sod(i%dig))
            c++;
    }
    return c;

}