class Solution {
    public int removeDuplicates(int[] nums) {
        int i,n=nums.length;
        int k=0;
        for(i=0;i<n;i++){
            if(k<2 || nums[i]!=nums[k-2]){
                nums[k]=nums[i];
                k++;
            }
        }
        return k;
    }
}

