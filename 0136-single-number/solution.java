class Solution {
    public int singleNumber(int[] nums) {
        int i,count=0;
        for(i=0;i<nums.length;i++){
            count=count^nums[i];
        }
        return count;
    }
}

