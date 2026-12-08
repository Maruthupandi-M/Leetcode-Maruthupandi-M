// Last updated: 08/12/2026, 11:29:46
1class Solution {
2    public int maxProfit(int[] prices) {
3        int minpri = Integer.MAX_VALUE;
4        int maxpro = 0;
5        for(int price:prices){
6            if(price<minpri)
7                minpri=price;
8            else if(price-minpri>maxpro)
9                maxpro=price-minpri;
10        }
11        return maxpro;
12    }
13}