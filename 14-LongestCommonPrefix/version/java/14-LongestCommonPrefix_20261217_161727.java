// Last updated: 17/12/2026, 16:17:27
1class Solution {
2    public String longestCommonPrefix(String[] strs) {
3       if(strs==null || strs.length==0)
4        return "";
5        String prefix = strs[0];
6        for(int i=1;i<strs.length;i++){
7            while(strs[i].indexOf(prefix)!=0){
8                prefix = prefix.substring(0,prefix.length()-1);
9                if(prefix.isEmpty())
10                    return "";
11            }
12        }
13        return prefix;
14 
15    }
16}