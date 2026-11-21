class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer>hs = new HashSet<>();
        int r,s;
        while(n!=1 && !hs.contains(n))
        {
            hs.add(n);
            s=0;
            while(n!=0)
            {
                r = n%10;
                s+=(r*r);
                n=n/10;
            }
            n=s;
        }
        return n==1;
    }
}