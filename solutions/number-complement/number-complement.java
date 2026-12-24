class Solution {
    public int findComplement(int n) {
        int t=n,i=0;
        while(t>0)
        {
            n = (n^(1<<i));
            i++;
            t=t>>1;
        }
        return n;
    }
}