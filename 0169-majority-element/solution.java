class Solution {
    public int majorityElement(int[] nums) {
        int c=0,a=0;
        for(int i=0;i<nums.length;i++){
            if(c==0){
                a=nums[i];
            }
            if(a==nums[i]){
                c++;
            }
            else{
                c--;
            }
        }
        return a;
    }
}
