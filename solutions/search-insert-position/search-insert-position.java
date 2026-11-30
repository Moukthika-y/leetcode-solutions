class Solution {
    public int searchInsert(int[] nums, int t) {
        int l = 0,h=nums.length-1;
        while(l<=h)
        {
            int mid = (l+h)/2;
            if(t==nums[mid])
                return mid;
            if(t<nums[mid])
                h = mid-1;
            else
                l=mid+1;
        }
        return l;
    }
}