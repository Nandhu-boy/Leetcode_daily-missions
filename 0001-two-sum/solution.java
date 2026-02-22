class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i,j,n=nums.length,t=0;
        int[] k=new int[2];
        for(i=0;i<n;i++)
        {
            for(j=i+1;j<n;j++)
            {
                if(nums[i]+nums[j]==target)
                {
                    k[0]=i;
                    k[1]=j;
                    break;
                }
            }
        }
        return k;
    }
}
