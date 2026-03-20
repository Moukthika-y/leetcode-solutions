class Solution:
    def removeDuplicates(self, nums: List[int]) -> int:
        b=[]
        for i in nums:
            if i not in b:
                b.append(i)
        for i in range(len(b)):
            nums[i]=b[i]
        return len(b)
        


