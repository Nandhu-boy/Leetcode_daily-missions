class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> l = new ArrayList<>();
        HashSet<Integer> set=new HashSet<>();
        int n=nums.length,i,j,count=0;
        for(i=0;i<n;i++){
            if(set.contains(nums[i])){
                l.add(nums[i]);
            }
            else{
                set.add(nums[i]);
            }
        }
        return l;
    }
}
