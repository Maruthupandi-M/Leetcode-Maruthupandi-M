// Last updated: 11/12/2026, 10:00:46
1class Solution {
2    public int removeElement(int[] nums, int val) {
3       int ind = 0;
4       for(int i=0;i<nums.length;i++){
5            if(nums[i]!=val){
6                nums[ind]=nums[i];
7                ind++;
8            }
9       }
10       return ind;
11    }
12}