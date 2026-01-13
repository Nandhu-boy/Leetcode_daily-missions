class Solution {
    public int climbStairs(int n) {
        int s1=1,s2=0;
        for(int i=0;i<n;i++)
        {
            int c=s1+s2;
            s2=s1;
            s1=c;
        }
        return s1;
    }
}
