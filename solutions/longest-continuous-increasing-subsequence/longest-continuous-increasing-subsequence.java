class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int maxl=1,l=1;
        for(int i=1;i<nums.length;i++)
        {
           if(nums[i]>nums[i-1])
                l++;
            else
                l=1;
            maxl = Math.max(maxl,l);
        }
        return maxl;
    }
}