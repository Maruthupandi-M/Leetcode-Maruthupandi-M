// Last updated: 14/12/2026, 11:28:04
1class Solution {
2    public int minStartValue(int[] nums) {
3        int curr=0;
4        int min=0;
5        for(int i=0;i<nums.length;i++){
6            curr=curr+nums[i];
7            if(curr<min)
8                min=curr;
9        }
10        return 1-min;
11    }
12}