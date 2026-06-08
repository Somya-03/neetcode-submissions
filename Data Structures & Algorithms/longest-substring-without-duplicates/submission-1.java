class Solution {
    public int lengthOfLongestSubstring(String s) {
        // HashSet<Character> set = new HashSet<>();
        // int end = 0, start = 0;
        // int maxLen = 0;
        // while(end<s.length()){
        //     if(set.isEmpty() || !set.contains(s.charAt(end))){
        //         set.add(s.charAt(end));
        //     } else if(set.contains(s.charAt(end))){
                
        //         while(set.isEmpty())
        //         set.add(s.charAt(end));
        //     }
        //     end++;
        // }
         HashSet<Character> set = new HashSet<>();
    int start = 0, end = 0;
    int maxLen = 0;

    while (end < s.length()) {

        if (set.add(s.charAt(end))) {
            // Window is valid
            maxLen = Math.max(maxLen, end - start + 1);
            end++;
        } else {
            // Window is invalid
            while (s.charAt(start) != s.charAt(end)) {
                set.remove(s.charAt(start));
                start++;
            }

            // Remove the previous occurrence of duplicate
            set.remove(s.charAt(start));
            start++;
        }
    }

    return maxLen;
    }
}
