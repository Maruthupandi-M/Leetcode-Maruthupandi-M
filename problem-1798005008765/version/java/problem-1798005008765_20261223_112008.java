// Last updated: 23/12/2026, 11:20:08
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
14        if(s.length()==1){
15            return s;
16        }
17        for(int i=0;i<s.length();i++){
18            for(int j=i;j<s.length();j++){
19                if(pal(s,i,j)){
20                    if( x.equals("") || x.length()<j-i+1){
21                        x=s.substring(i,j+1);
22                    }
23                }
24            }
25        }
26        return x;
27    }
28}