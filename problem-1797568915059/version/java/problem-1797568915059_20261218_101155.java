// Last updated: 18/12/2026, 10:11:55
1class Solution {
2    public int strStr(String haystack, String needle) {
3        boolean res = haystack.contains(needle);
4        if(!res)
5            return -1;
6        else
7            return haystack.indexOf(needle);
8       
9    }
10}