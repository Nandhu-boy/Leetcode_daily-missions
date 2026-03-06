class Solution {
    public boolean checkOnesSegment(String s) {
        int i;
        int n=s.length();
        if(n==1){
            return true;
        }
        for(i=1;i<n;i++){
            if(s.charAt(i-1)=='0' && s.charAt(i)=='1'){
                return false;
            }
        }
        return true;
    }
}
