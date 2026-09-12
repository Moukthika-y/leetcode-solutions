int commonFactors(int a, int b) {
    int c=0;
    for(int i=2;i<=fmin(a,b);i++)
    {
        if (a%i==0 && b%i==0)
            c++;
    }
    return c+1;
}