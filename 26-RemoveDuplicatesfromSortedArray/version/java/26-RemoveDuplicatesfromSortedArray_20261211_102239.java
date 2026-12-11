// Last updated: 11/12/2026, 10:22:39
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        Set<Integer> set = new LinkedHashSet<>();
4            for(int num:nums){
5                set.add(num);
6            }
7            //int arr[] = new int[set.size()];
8            int i=0;
9            for(int num:set){
10                nums[i] = num;
11                i++;
12            }
13        return set.size();
14        
15    }
16}