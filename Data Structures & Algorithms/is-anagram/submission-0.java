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
            chh =  s.charAt(i);
            if(!hmap.containsKey(chh)) return false;
            c = hmap.get(chh);
            if(c>1) hmap.put(chh,--c);
            else hmap.remove(chh);
        }
        if(hmap.isEmpty()) return true;
        return false;
    }
}
