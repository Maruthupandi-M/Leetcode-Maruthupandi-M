// Last updated: 14/12/2026, 09:59:21
1class Solution {
2    public int largestAltitude(int[] gain) {
3        int curr=0;
4        int high = 0;
5        for(int i=0;i<gain.length;i++){
6            curr=curr+gain[i];
7            if(curr>high)
8                high = curr;
9        }
10        return high;
11    }
12}