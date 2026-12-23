// Last updated: 23/12/2026, 12:11:42
1class Solution {
2    public boolean palind(String s,int l,int r){
3        while(l<r){
4            if(s.charAt(l)!=s.charAt(r)){
5                return false;
6            }
7            l++;
8            r--;
9        }
10        return true;
11    }
12    public String longestPalindrome(String s) {
13       String ans = "";
14       for(int i=0;i<s.length();i++){
15        for(int j=i;j<s.length();j++){
16            if(palind(s,i,j)){
17                if(ans.equals("")||ans.length()<j-i+1)
18                    ans = s.substring(i,j+1);
19            }
20        }
21       }
22       return ans;
23    }
24}