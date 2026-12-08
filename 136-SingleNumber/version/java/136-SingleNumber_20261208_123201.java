// Last updated: 08/12/2026, 12:32:01
1class Solution {
2    public int singleNumber(int[] nums) {
3        int i,ans=0;
4        for(i=0;i<nums.length;i++){
5            ans = ans^nums[i];
6        }
7        return ans;
8    }
9}