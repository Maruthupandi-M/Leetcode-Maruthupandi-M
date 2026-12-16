// Last updated: 16/12/2026, 13:45:44
1class Solution {
2    public int pivotIndex(int[] nums) {
3        int totalsum=0;
4        for(int num:nums){
5            totalsum+=num;
6        }
7        int leftsum=0;
8        for(int i=0;i<nums.length;i++){
9            int rightsum = totalsum-leftsum-nums[i];
10            if(leftsum==rightsum)
11                return i;
12            leftsum+=nums[i];
13        }
14        return -1;
15    }
16}