class Solution {
    void merge(int[]a,int l,int mid,int h)
    {
        int i=l,j=mid+1,k=0;
        int[] c = new int[a.length];
        while(i<=mid && j<=h)
        {
            if(a[i]<a[j])
                c[k++] = a[i++];
            else
                c[k++]=a[j++];
        }
        while(i<=mid)
            c[k++] = a[i++];
        while(j<=h)
            c[k++] = a[j++];
        for(i=l,k=0;i<=h;i++,k++)
            a[i] = c[k];
        
    }
    void mergeSort(int []a,int l,int h)
    {
        if(l<h)
        {
            int mid = (l+h)/2;
            mergeSort(a,l,mid);
            mergeSort(a,mid+1,h);
            merge(a,l,mid,h);
        }
    }
    public int[] sortArray(int[] nums) {
        int l=0,h=nums.length-1;
        mergeSort(nums , l,h);
        return nums;

    }
}