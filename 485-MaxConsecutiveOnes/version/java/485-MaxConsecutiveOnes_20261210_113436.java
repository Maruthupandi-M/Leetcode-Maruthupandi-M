// Last updated: 10/12/2026, 11:34:36
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        //Set<Integer> set = new HashSet<>();
4        int c=0;
5        int maxcount=0;
6        for(int num:nums){ 
7            if(num==1){
8                c++;
9                maxcount=Math.max(maxcount,c);
10            }
11            else
12                c=0;
13        }
14        return maxcount;
15    }
16}