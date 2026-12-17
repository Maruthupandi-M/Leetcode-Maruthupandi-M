// Last updated: 17/12/2026, 10:07:42
1class Solution {
2    public boolean isPalindrome(String s) {
3        String ans = "";
4        for(int i=0;i<s.length();i++){
5            char ch = s.charAt(i);
6            if(Character.isLetter(ch) || Character.isDigit(ch))
7                ans = ans+ch;
8        }
9        ans = ans.toLowerCase();
10        String str = new StringBuilder(ans).reverse().toString();
11        return ans.equals(str);
12    }
13}