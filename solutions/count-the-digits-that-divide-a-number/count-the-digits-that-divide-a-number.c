int countDigits(int n) {
    int t=n,c=0,rem;
    while(n!=0)
    {
        rem = n%10;
        if(t%rem==0)
            c+=1;
        n/=10;
    }
    return c;
}