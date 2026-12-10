// Last updated: 10/12/2026, 12:02:53
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3       Set<Integer> s = new HashSet<>();
4       for(int ele:nums)
5        if(!s.add(ele))
6            return true;
7      
8       return false;
9    }
10}