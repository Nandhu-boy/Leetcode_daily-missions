class Solution {
    public int removeElement(int[] nums, int val) {
        int l=0,r=nums.length,k=0;
        while(l<r){
            if(nums[l]!=val){
                nums[k]=nums[l];
                k++;
            }
            l++;
        }
        return k;

    }
}
