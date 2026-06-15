class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1=nums1.length,n2=nums2.length;
        int i,j,n=n1+n2;
        int[] nums3=new int[n];
        for(i=0;i<n1;i++){
            nums3[i]=nums1[i];
        }
        for(j=0;j<n2;j++){
            nums3[n1+j]=nums2[j];
        }
        Arrays.sort(nums3);
        int n3=nums3.length;
        if(n3%2!=0){
            return nums3[n3/2];
        }
        return (nums3[(n3-1)/2]+nums3[n3/2]) / 2.0;
    }
}
