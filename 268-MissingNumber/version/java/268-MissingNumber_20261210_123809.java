// Last updated: 10/12/2026, 12:38:09
1class Solution {
2    public int missingNumber(int[] nums) {
3        Set<Integer> seen = new HashSet<>();
4        for(int num:nums){
5            seen.add(num);
6        }
7        //List<Integer> miss = new ArrayList<>();
8        for(int i=0;i<=nums.length;i++){
9            if(!seen.contains(i))
10                return i;
11        }
12        return -1;
13    }
14}