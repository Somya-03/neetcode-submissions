class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int end = 0, start = 0;
        int maxLen = 0;
        while(end<s.length()){
            if(set.isEmpty() || !set.contains(s.charAt(end))){
                set.add(s.charAt(end));
                maxLen = Math.max(maxLen,end-start+1);
            } else if(set.contains(s.charAt(end))){
                while(set.contains(s.charAt(end))){
                    if(s.charAt(start)==s.charAt(end)){
                        start++;
                        break;
                    }
                    set.remove(s.charAt(start));
                    start++;
                }
            }
            end++;
        }
        return maxLen;
    }
}
