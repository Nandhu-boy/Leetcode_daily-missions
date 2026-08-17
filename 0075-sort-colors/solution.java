class Solution {
    public int[] sortColors(int[] nums) {
        int k=0;
        for(int i=0;i<nums.length-1;i++){
            boolean flag=true;
            for(int j=0;j<nums.length-i-1;j++){
                if(nums[j]>nums[j+1]){
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                    flag=true;
                }
                if(flag==false){
                    break;
                }
            }
        }
        return nums;
    }
}
