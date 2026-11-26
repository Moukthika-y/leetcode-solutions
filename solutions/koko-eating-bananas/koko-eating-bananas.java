class Solution {
    public int minEatingSpeed(int[] piles, int hr) {
        int l=1,h=0;
        for(int i=0;i<piles.length;i++)
            if(piles[i]>h)
                h=piles[i];
        while(l<h)
        {
            int mid = (l+h)/2;
            int t=0;
            for(int p: piles)
            {
                t+=(int)Math.ceil((double)p/mid);
            }
            if(t<=hr)
            h = mid;
            else
            l=mid+1;
        }
        return l;
    }
}