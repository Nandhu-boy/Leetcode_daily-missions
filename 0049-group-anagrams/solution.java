class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0) {
            return new ArrayList<>();
        }
        List<List<String>> result=new ArrayList<>();
        List<String> temp=new ArrayList<>();
        for(int i=0;i<strs.length;i++){
            char[] charArray = strs[i].toCharArray();
            Arrays.sort(charArray);
            String k=String.valueOf(charArray);
            temp.add(k);
        }
        boolean[] visited=new boolean[strs.length];
        
        for(int i=0;i<temp.size();i++){
            if(visited[i]){continue;}
            List<String> p=new ArrayList<>();
            for(int j=0;j<temp.size();j++){
                if(temp.get(i).equals(temp.get(j))){
                    p.add(strs[j]);
                    visited[j]=true;
                }
            }
            result.add(p);
        }
        return result;
    }
}
