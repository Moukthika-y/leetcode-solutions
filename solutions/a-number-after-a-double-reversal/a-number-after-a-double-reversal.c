int reverse(int n)
{
     int rev=0,rem;
    while(n!=0)
    {
        rem = n%10;
        rev= rev*10 +rem;
        n=n/10;
    }
    return rev;
}
bool isSameAfterReversals(int num) {
    int t = num,rev1,rev2;
    rev1 = reverse(num);
    rev2 = reverse(rev1);
    if (rev2 == t)
        return true;
    else
        return false;
}

