class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i;
        for(i=0;i<n;i++)
        {
            nums1[m+i]=nums2[i];
        }
        
        for(i=0;i<m+n;i++)
        {
            for(int j=i+1;j<m+n;j++)
            {
                if(nums1[i]>nums1[j])
                {
                    int t;
                    t=nums1[i];
                    nums1[i]=nums1[j];
                    nums1[j]=t;
                }
            }
        }
    }
}
