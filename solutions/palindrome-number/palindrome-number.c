bool isPalindrome(int x) {
    int t,rem;
    long int rev =0;
    t = x;
    while(x!=0)
    {
        rem = x%10;
        rev = rev*10+rem;
        x/=10;
    }
    if(t==rev && t>=0)
        return true;
    else
        return false;
}