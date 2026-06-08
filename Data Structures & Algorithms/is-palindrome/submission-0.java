class Solution {
    public boolean isPalindrome(String s) {
        char[] ch = s.replace(" ","").toCharArray();
        int start = 0;
        int end = ch.length-1;
        while(start<end){
            if(!String.valueOf(ch[start]).matches("[0-9a-zA-Z]") 
                    || !String.valueOf(ch[end]).matches("[0-9a-zA-Z]")){
                        if(!String.valueOf(ch[start]).matches("[0-9a-zA-Z]")) start++;
                        if(!String.valueOf(ch[end]).matches("[0-9a-zA-Z]")) end--;
                        continue;
            }
            if(Character.toLowerCase(ch[start])!=Character.toLowerCase(ch[end])){
                return false;
            } 
            start++;
            end--;
        }
        return true;
    }
}
