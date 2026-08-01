bool canBeIncreasing(int* nums, int n) {
    int rem=0;
    for(int i=1;i<n;i++)
    {
        if(nums[i-1]>=nums[i])
        {
            rem++;

            if(rem>1)
                return false;
            
            if(i==1 || nums[i-2]<nums[i])
                nums[i-1]=nums[i];
            else
                nums[i]=nums[i-1];
        }
    }
    return true;
}