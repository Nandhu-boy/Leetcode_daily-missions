class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length,sum=0;
        int expectedsum=(n*(n+1))/2;
        for(int i:nums){
            sum+=i;
        }
        return expectedsum-sum;
    }
}
