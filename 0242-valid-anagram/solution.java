class Solution {
    public boolean isAnagram(String s, String t) {
        String s1=s.replaceAll("\\s","").toLowerCase();
        String s2=t.replaceAll("\\s","").toLowerCase();
        int n1=s1.length();
        int n2=s2.length();
        if(n1!=n2){
            return false;
        }
        char[] a = s.toCharArray();
        char[] b = t.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a,b);
    }
}
