// Last updated: 21/12/2026, 22:35:58
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int currsum = 0;
4        int maxsum = Integer.MIN_VALUE;
5        for(int i=0;i<nums.length;i++){
6            int temp = currsum+nums[i];
7            if(temp<nums[i])
8                currsum = nums[i];
9            else
10                currsum=temp;
11            if(maxsum<currsum)
12                maxsum=currsum;
13        }
14        return maxsum;
15    }
16}