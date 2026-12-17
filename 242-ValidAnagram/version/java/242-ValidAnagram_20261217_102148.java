// Last updated: 17/12/2026, 10:21:48
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        if(s.length()!=t.length())
4            return false;
5        char[] c1 = s.toCharArray();
6        char[] c2 = t.toCharArray();
7        Arrays.sort(c1);
8        Arrays.sort(c2);
9        return Arrays.equals(c1,c2);
10
11    }
12}