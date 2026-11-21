class Solution:
    def isPowerOfTwo(self, n: int) -> bool:
        return (n>0 )and (n & n-1 ==0)
    '''
        while(n%2==0):
            n=n//2
        return n==1
        '''
'''
        for i in range(0,n//2+1):
            if n== 2**i:
                return True
        return False
'''
