class Solution {
    public String reverseWords(String s) {
        String[] str=s.trim().split("\\s+");
        int i,n=str.length;
        String rev="";
        for(i=n-1;i>=0;i--)
        {
            rev+=str[i];
            if(i!=0)
            {
                rev+=" ";
            }
        }
        return rev;
    }
}
