// Last updated: 17/12/2026, 14:42:52
1class Solution {
2    public int firstUniqChar(String s) {
3        int ch[] = new int[26];
4        for(char c:s.toCharArray())
5            ch[c-'a']++;
6        for(int i=0;i<s.length();i++){
7            if(ch[s.charAt(i)-'a']==1)
8                return i;
9        }
10        
11        return -1;
12    }
13}