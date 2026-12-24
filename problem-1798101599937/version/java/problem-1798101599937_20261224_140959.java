// Last updated: 24/12/2026, 14:09:59
1class Solution {
2    public boolean isPalindrome(String s) {
3        String ans = "";
4        for(int i=0;i<s.length();i++){
5            char ch = s.charAt(i);
6            if(Character.isLetter(ch) || Character.isDigit(ch))
7                ans = ans+ch;
8        }
9        ans = ans.toLowerCase();
10        int right=ans.length()-1;
11        for(int left=0;left<right;left++){
12            if(ans.charAt(left)!=ans.charAt(right))
13                return false;
14            right--;
15        }
16        return true;
17    }
18}