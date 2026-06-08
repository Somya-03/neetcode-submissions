class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> hmap = new HashMap<>();
        for(char ch: t.toCharArray()){
            hmap.put(ch,hmap.getOrDefault(ch,0)+1);
        }
        System.out.println(hmap);
        int c=0;
        char chh='\0';
        for(int i=0;i<s.length();i++){
            //chh =  s.charAt(i);
            if(!hmap.containsKey(s.charAt(i))) return false;
            c = hmap.get(s.charAt(i));
            if(c>1) hmap.put(s.charAt(i),--c);
            else hmap.remove(s.charAt(i));
        }
        if(hmap.isEmpty()) return true;
        return false;
    }
}
