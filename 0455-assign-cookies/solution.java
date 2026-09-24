class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int count=0,k=0;
        Arrays.sort(g);
        Arrays.sort(s);
        for(int i=0;i<g.length;i++){
            for(int j=k;j<s.length;j++){
                if(s[j]>=g[i]){
                    count++;
                    k=j+1;
                    break;
                }
            }
            if(k>=s.length){
                break;
            }
        }
        return count;
    }
}
