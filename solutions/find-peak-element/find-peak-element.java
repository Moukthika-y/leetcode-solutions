class Solution {
    public int findPeakElement(int[] nums) {
        int l=0,h=nums.length-1;

        while(l<h)
        {
            int mid =(l+h)/2;
            if(mid+1!=nums.length && nums[mid]<nums[mid+1])
                l=mid+1;
            else if(mid+1!=nums.length && nums[mid]>nums[mid+1])
                h = mid;
            if(h==l)
                return h;
        }
        return h;
    }
}