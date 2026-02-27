class Solution {
    public int lengthOfLastWord(String s) {
        String[] str=s.split(" ");
        int n=str.length,k=0;
        k=str[n-1].length();
        return k;
    }
}
