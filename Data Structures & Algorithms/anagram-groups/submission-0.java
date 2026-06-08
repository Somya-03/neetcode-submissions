class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> hmap = new HashMap<>();
        for(String s: strs){
            char[] charArray = s.toCharArray();
            Arrays.sort(charArray);
            String st = new String(charArray);
            if(hmap.containsKey(st)){
                hmap.get(st).add(s);
            } else{
                hmap.put(st, new ArrayList<>());
                hmap.get(st).add(s);
            }
        }

        return new ArrayList<>(hmap.values());
        
    }
}