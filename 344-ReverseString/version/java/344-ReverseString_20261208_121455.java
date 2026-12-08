// Last updated: 08/12/2026, 12:14:55
1class Solution {
2    public void reverseString(char[] s) {
3        
4        for(int i=s.length-1;i>=s.length/2;i--){ 
5            char temp = s[s.length-i-1];
6            s[s.length-i-1] = s[i];
7            s[i] = temp;
8        }
9    }
10}