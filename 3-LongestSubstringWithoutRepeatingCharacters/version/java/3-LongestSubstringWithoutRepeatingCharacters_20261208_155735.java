// Last updated: 08/12/2026, 15:57:35
1class Solution {
2    public int lengthOfLongestSubstring(String s) {
3       Set<Character> ch = new HashSet<>();
4       int left = 0;
5       int maxlength = 0;
6       for(int i=0;i<s.length();i++){
7            char curr = s.charAt(i);
8            while(ch.contains(curr)){
9                ch.remove(s.charAt(left));
10                left++;
11
12            }
13            ch.add(curr);
14            maxlength = Math.max(maxlength,i-left+1);
15       }
16       return maxlength;
17    }
18}