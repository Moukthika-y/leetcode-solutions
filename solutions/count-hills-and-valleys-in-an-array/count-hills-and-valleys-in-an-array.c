int countHillValley(int* nums, int numsSize) {
    int c=0,n=numsSize;
    for(int i=1;i<n-1;i++)
    {
        if(nums[i]==nums[i-1])
            continue;
            
        int j=i+1;
        while(j<n && nums[j]==nums[i])
            j++;
        int k = i-1;
        while(k>=0 && nums[k]==nums[i])
            k--;
        if(k>=0 && j<n)
        {
            if(nums[k]<nums[i] && nums[j]<nums[i])
                c++;
            else if(nums[k]>nums[i] && nums[j]>nums[i])
                c++;
        }
    }
    return c;
}