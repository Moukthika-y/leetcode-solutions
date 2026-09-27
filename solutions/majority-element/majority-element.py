class Solution:
    def majorityElement(self, nums: list[int]) -> int:
        l=list(set(nums))
        for i in l:
            if nums.count(i)>(len(nums)/2):
                return i
        # res,count =0,0
        # for i in nums:
        #     if count==0:
        #         res=i
        #     count+=(1 if i==res else -1)
        # return res
            

        