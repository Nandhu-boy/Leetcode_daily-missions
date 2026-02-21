class Solution {
    public int[] searchRange(int[] nums, int target) {
        int low=0,high=nums.length-1;
        int[] arr=new int[2];
        arr[0]=arr[1]=-1;
        int i=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid] == target){
                i=mid;
                high=mid-1;
                }
            else if(nums[mid] < target){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        arr[0]=i;
        
        low = 0;
        high = nums.length - 1;
        int j = -1;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            if (nums[mid] == target) {
                j = mid;
                low = mid + 1; 
            } 
            else if (nums[mid] < target) {
                low = mid + 1;
            } 
            else {
                high = mid - 1;
            }
        }
        arr[1]=j;

        return arr;
    }
}

