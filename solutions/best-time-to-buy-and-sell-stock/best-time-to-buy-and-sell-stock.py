class Solution:
    def maxProfit(self, prices: list[int]) -> int:
        # prof,maxProf=0,0
        # for i in range(len(prices)):
        #     for j in range(i+1,len(prices)):
        #         p = prices[j]-prices[i]
        #         maxProf = p if p>maxProf else maxProf

        # return maxProf
        b,maxProf=0,0
        for s in range(1,len(prices)):
            if prices[b]>prices[s]:
                b=s
            else:
                if(prices[s]-prices[b] > maxProf):
                    maxProf = prices[s]-prices[b]
        return maxProf



        
            