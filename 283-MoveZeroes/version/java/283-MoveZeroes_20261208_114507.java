// Last updated: 08/12/2026, 11:45:07
1class Solution {
2    public void moveZeroes(int[] nums) {
3        int insert = 0;
4        for(int num:nums){
5            if(num!=0){ 
6                nums[insert]=num;
7                insert++;
8            }
9        }
10        while(insert<nums.length){
11            nums[insert]=0;
12            insert++;
13        }
14        //return nums;
15    }
16}