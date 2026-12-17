// Last updated: 17/12/2026, 09:27:34
1class Solution {
2    public void reverseString(char[] s) {
3        int n = s.length;
4        int left;
5        int right = n-1;
6        for(left=0;left<n/2;left++){
7            char temp = s[left];
8            s[left] = s[right];
9            s[right] = temp;
10            right--;
11        }
12    }
13}