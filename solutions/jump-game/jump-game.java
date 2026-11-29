class Solution {
    public boolean canJump(int[] nums) {
        int target = nums.length-1;
        for(int cur=nums.length-2;cur>=0;cur--)
        {
            if(cur + nums[cur]>=target)
                target = cur;
        }
        return target==0;
    }
}

