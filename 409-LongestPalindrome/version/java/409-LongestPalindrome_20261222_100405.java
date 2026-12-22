// Last updated: 22/12/2026, 10:04:05
1class Solution {
2    public int longestPalindrome(String s) {
3        int[] freq = new int[128];
4        int length = 0;
5        for(char ch : s.toCharArray()){
6            freq[ch]++;
7            if(freq[ch]%2==0){
8                length+=2;
9            }
10        }
11        if(length<s.length()){
12            length+=1;
13        }
14        return length;
15    }
16}