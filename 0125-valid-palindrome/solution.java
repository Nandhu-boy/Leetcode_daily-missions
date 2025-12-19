class Solution {
    public boolean isPalindrome(String s) {
        String str=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        char[] chr=str.toCharArray();
        String rev="";
        int n=chr.length,i;
        for(i=n-1;i>=0;i--)
        {
            rev+=chr[i];
        }
        if(rev.equals(str))
        {
            return true;
        }
        return false;
    }
}
