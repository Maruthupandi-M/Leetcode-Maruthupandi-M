// Last updated: 23/12/2026, 11:37:33
1class Solution {
2    public boolean  pal(String s,int l,int r){
3        while(l<r){
4            if(s.charAt(l)!= s.charAt(r)){
5                return false;
6            }
7            else{
8            l++;
9            r--;}
10        }
11        return true;
12    }
13    public String longestPalindrome(String s) {
14        String x="";
15       
16        for(int i=0;i<s.length();i++){
17            for(int j=i;j<s.length();j++){
18                if(pal(s,i,j)){
19                    if( x.equals("") || x.length()<j-i+1){
20                        x=s.substring(i,j+1);
21                    }
22                }
23            }
24        }
25        return x;
26    }
27}