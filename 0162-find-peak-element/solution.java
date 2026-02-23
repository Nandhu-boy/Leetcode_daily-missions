class Solution {
    public int findPeakElement(int[] nums) {
        int i,max=nums[0],idx=0,n=nums.length;
        for(i=0;i<n;i++){
            if(max<=nums[i]){
                max=nums[i];
                idx=i;
            }
        }
        return idx;
    }
}


