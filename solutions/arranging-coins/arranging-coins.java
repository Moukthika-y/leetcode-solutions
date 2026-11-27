class Solution {
    public int arrangeCoins(int n) {
        long s=0;
        int c=0;
        for(long i=1;s<n;i++)
        {
            s+=i;
            c++;
        }   
        if(s>n)
        return c-1;
        else
            return c;
    }
}