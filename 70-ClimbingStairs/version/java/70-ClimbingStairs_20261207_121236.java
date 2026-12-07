// Last updated: 07/12/2026, 12:12:36
1class Solution {
2    public int climbStairs(int n) {
3       if(n<=2)
4       return n;
5       int p2=1;
6       int p1=2;
7    for(int i=3;i<=n;i++){
8        int curr=p1+p2;
9        p2=p1;
10        p1=curr;
11    }
12    return p1;
13    }
14}