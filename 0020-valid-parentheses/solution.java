class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack=new ArrayDeque<>();
        int i=0,n=s.length();
        for(i=0;i<n;i++){
            char c=s.charAt(i);
            if(c=='(' || c=='[' || c=='{'){
                stack.push(c);
            }
            else{
                if(stack.isEmpty()){
                    return false;
                }
                char top=stack.pop();
                if(top=='(' && c!=')'){
                    return false;
                }
                if(top=='{' && c!='}'){
                    return false;
                }
                if(top=='[' && c!=']'){
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
