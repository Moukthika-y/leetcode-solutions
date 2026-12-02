class Solution {
    
    int partition(int[]nums,int l,int h)
    {
        int pivot = nums[l],i=l,j=h,temp;
        while(i<j)
        {
            while(i<h && nums[i]<=pivot)
                i++;
            while(j>=0 && nums[j]>pivot)
                j--;
            if(i<j)
            {
                temp = nums[i];
                nums[i] = nums[j];
                nums[j]=temp;
            }
        }
        temp = nums[l];
        nums[l] = nums[j];
        nums[j]=temp;
        return j;
    }
    void quick(int[] nums,int l,int h)
    {
        if(l<h)
        {
            int j = partition(nums,l,h);
            quick(nums,l,j-1);
            quick(nums,j+1,h);
        }
    }
    public void sortColors(int[] nums) {
        quick(nums,0,nums.length-1);
    
    }
}