// Last updated: 12/12/2026, 10:28:26
1class Solution {
2    public int majorityElement(int[] nums) {
3        Arrays.sort(nums);
4        return nums[nums.length/2];
5    }
6}