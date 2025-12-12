class Solution {
    public int majorityElement(int[] nums) {
        int i,j,n=nums.length,count=0;
        for(i=0;i<n;i++)
        {
            count=0;
            for(j=0;j<n;j++)
            {
                if(nums[i]==nums[j])
                {
                    count++;
                }
            }
            if(count>(n/2))
            {
                return nums[i];
            }
        }
        return -1;
    }
}
