class Solution:
    def strStr(self, haystack: str, needle: str) -> int:
        # return haystack.find(needle)
        if needle in haystack:
            for i in range(0,len(haystack)):
                for j in range(i,len(haystack)):
                    if needle == haystack[i:j+1] and len(needle)>=len(haystack[i:j]):
                        return i
        else:
            return -1
        
        

        