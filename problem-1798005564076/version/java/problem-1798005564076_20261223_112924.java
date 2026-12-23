// Last updated: 23/12/2026, 11:29:24
1class Solution {
2    public boolean  pal(String s,int l,int r){
3        while(l<r){
4            if(s.charAt(l)!= s.charAt(r)){
5                return false;
6            }
7            l++;
8            r--;
9        }
10        return true;
11    }
12    public String longestPalindrome(String s) {
13        String x="";
14       
15        for(int i=0;i<s.length();i++){
16            for(int j=i;j<s.length();j++){
17                if(pal(s,i,j)){
18                    if( x.equals("") || x.length()<j-i+1){
19                        x=s.substring(i,j+1);
20                    }
21                }
22            }
23        }
24        return x;
25    }
26}