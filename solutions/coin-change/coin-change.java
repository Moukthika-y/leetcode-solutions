class Solution {
    public int coinChange(int[] coins, int amt) {
        int[] dp = new int[amt+1];
        Arrays.fill(dp, amt+1);
        dp[0] = 0;
        for(int i=1;i<=amt;i++)
        {
            for(int c:coins)
            {
                if(i-c>=0)
                    dp[i] = Math.min(dp[i],1+dp[i-c]);
            }
        }
        if(dp[amt]==amt+1)
            return -1;
        return dp[amt];
    }
}