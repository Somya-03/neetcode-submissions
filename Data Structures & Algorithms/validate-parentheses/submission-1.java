class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        char ch;
        for(int i=0;i<s.length();i++){
            ch = s.charAt(i);
            if(ch=='{') stack.push('}');
            else if(ch=='[') stack.push(']');
            else if(ch=='(') stack.push(')');
            else{
                if(stack.empty() || stack.pop()!=ch ) return false;
            }

            // if(stack.empty()){
            //     stack.push(s.charAt(i));
            // } else if ((stack.peek()=='{' && s.charAt(i)=='}') || (stack.peek()=='(' && s.charAt(i)==')')
            //              || (stack.peek()=='[' && s.charAt(i)==']') ){
            //     stack.pop();
            // } else if(s.charAt(i)=='(' || s.charAt(i)=='{' || s.charAt(i)=='['){
            //     stack.push(s.charAt(i));
            // }else {
            //     return false;
            // }
        }
        if(!stack.empty()) return false;
        return true;
    }
}
