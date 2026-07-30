int sumBase(int n, int k) {
    int sum=0,rem,num=0,i=0;
    
    while(n>=k)
    {
        rem = n%k;
        num  += rem*pow(10,i);
        n=n/k;
        i++;
    }
    num += n*pow(10,i);
    // if(num%9==0)
    //     return 9;
    // else
    //     return num %9;
    while(num!=0)
    {
        rem = num%10;
        sum+=rem;
        num/=10;
    }
    return sum;
}