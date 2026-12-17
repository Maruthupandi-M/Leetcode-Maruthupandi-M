// Last updated: 17/12/2026, 15:00:34
1class Solution {
2    public boolean canConstruct(String ransomNote, String magazine) {
3        if(ransomNote.length()>magazine.length())
4            return false;
5        int[] freq = new int[26];
6        for(char c : magazine.toCharArray()){
7            freq[c-'a']++;
8        }
9        for(char c:ransomNote.toCharArray()){
10            freq[c-'a']--;
11            if(freq[c-'a']<0)
12                return false;
13        }
14        return true;
15    }
16}