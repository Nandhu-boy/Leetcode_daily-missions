class Solution {
    public int lengthOfLastWord(String s) {
        String[] str=s.split(" ");
        int n=str.length,i,count=0,k=0;
        for(i=0;i<n;i++)
        {
            count++;
            if(count==n)
            {
                k=str[i].length();
            }
        }return k;
    }
}
