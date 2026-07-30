int reverse(int x){
    int rem,t;
    long int rev=0;
    t=x;
    while(x!=0)
    {
        rem=x%10;
        rev=rev*10 + rem;
        x/=10;
    }
    if(rev>=INT_MAX || rev<=INT_MIN)
        return 0;
    return rev;
}