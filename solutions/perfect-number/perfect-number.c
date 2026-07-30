bool checkPerfectNumber(int num) {
    int sum =1,i;
    if(num==1)
        return false;
    for(i=2;i*i<=num;i++)
    {
        if(num%i==0 && num/i!=i)
            sum+=i+num/i;
    }
    if(sum==num)
        return true;
    else
        return false;
}