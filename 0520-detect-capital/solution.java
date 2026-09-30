class Solution {
    public boolean detectCapitalUse(String word) {
        int t=0,f=0,s=0;
        for(int i=0;i<word.length();i++){
            int c=word.charAt(i);
            if(c>=65 && c<=90){
                t++;
            }
            if((c>=65 && c<=90)&&(i==0)){
                f++;
            }
            if(c>=97 && c<=122){s++;}
            if(s==word.length()){return true;}
            if(t==word.length()){return true;}
        }
        if(f==1 && t==1){return true;}
        return false;
    }
}
