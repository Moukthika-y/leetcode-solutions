class Solution {
    public int[] evenOddBit(int n) {
        int i=0,e=0,o=0;
        while(n>0)
        {
            if((n&1)==1)
            {
                if((i&1)==0)
                    e++;
                else
                    o++;
            }
            n=n>>1;
            i++;
        }
        int [] d = {e,o};
        // d[0]=e;
        // d[1]=o;
        return d;
    }
}