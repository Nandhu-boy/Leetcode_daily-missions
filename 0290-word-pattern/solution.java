class Solution {
    public boolean wordPattern(String pattern, String s) {
        char[] p=pattern.toCharArray();
        String[] str=s.split(" ");
        HashMap <Character,String> h=new HashMap<>();
        if(p.length!=str.length){
            return false;
        }
        for(int i=0;i<p.length;i++){
            if (h.containsValue(str[i]) && !h.containsKey(p[i])) {
                return false;
            }
            h.put(p[i],str[i]);
        }
        int count=0;
        for(int i=0;i<p.length;i++){
            if(h.get(p[i]).equals(str[i])){
                count++;
            }
        }
        if(count==p.length){
            return true;
        }
        
        return false;
    }
}
