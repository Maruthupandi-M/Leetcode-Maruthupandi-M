// Last updated: 07/12/2026, 10:26:36
1class Solution {
2    public int fib(int n) {
3    if(n<=1)
4        return n;
5    int p2=0;
6    int p1=1;
7    int curr=0;
8    for(int i=2;i<=n;i++){
9        curr=p1+p2;
10        p2=p1;
11        p1=curr;
12    }
13    return curr;
14    }
15}