class Solution {
    public int findPairs(int[] nums, int k) {
        HashSet<Integer> hs = new HashSet<>();
        int c=0;
        for(int x: nums)
        {
            hs.add(x);
        }
        if (k == 0) {
            HashSet<Integer> seen = new HashSet<>();

            for (int x : nums) {
                if (seen.contains(x) && hs.contains(x)) {
                    c++;
                    hs.remove(x);
                }
                seen.add(x);
            }
            return c;
        }
        for(int x: hs )
        {
            if(hs.contains(x+k))
                c++;        
        }
        return c;
    }
}