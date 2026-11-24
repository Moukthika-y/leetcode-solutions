class Solution:
    def removeDuplicates(self, s: str, k: int) -> str:
        st = []
        for i in s:
            c=0
            if not st or st[-1][0]!=i:
                st.append([i,1])
            else:
                st[-1][1]=st[-1][1]+1
            if(st[-1][1]==k):
                st.pop()
        res = ""
        for i,j in st:
            res = res+ i*j
        return res
            
        