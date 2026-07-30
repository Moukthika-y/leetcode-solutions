class Solution:
    def accountBalanceAfterPurchase(self, purchaseAmount: int) -> int:
        p=purchaseAmount
        if (p%10==0):
            ans=100-p
        elif( (p%10) >= 5):
            ans= 100 - (10*(math.ceil(p/10)))
        else:
            ans=100 - (10*(math.floor(p/10)))
        return ans
        
        