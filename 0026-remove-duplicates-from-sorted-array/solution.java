class Solution {
    public int removeDuplicates(int[] nums) {
        int i,k=0,l=nums.length;
        for(i=0;i<l;i++)
        {
            if(nums[k]!=nums[i])
            {
                k++;
            }
            nums[k]=nums[i];
        }
        return k+1;
    }

}
