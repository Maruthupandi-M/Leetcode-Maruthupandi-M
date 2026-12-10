// Last updated: 10/12/2026, 11:51:37
1class Solution {
2    public int thirdMax(int[] nums) {
3        int n=nums.length;
4        long first = Long.MIN_VALUE;
5        long second = Long.MIN_VALUE;
6        long third = Long.MIN_VALUE;
7        for(int num:nums){
8            if(num==first || num==second || num==third)
9                continue;
10            if(num>first){
11                third=second;
12                second=first;
13                first=num;
14
15            }
16            else if(num>second){
17                third=second;
18                second=num;
19            }
20            else if(num>third){
21                third=num;
22            }
23        }
24        return (int)(third == Long.MIN_VALUE ? first:third);
25    }
26}