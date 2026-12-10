// Last updated: 10/12/2026, 11:13:12
1class Solution {
2    public int coinChange(int[] coins, int amount) {
3        int max = amount+1;
4        int[] dp = new int[amount+1];
5        Arrays.fill(dp,max);
6        dp[0] = 0;
7        for(int i=1;i<=amount;i++){
8            for(int coin:coins){
9                if(coin<=i)
10                    dp[i] = Math.min(dp[i],1+dp[i-coin]);
11            }
12        }
13        return dp[amount]>amount?-1:dp[amount];
14    }
15}