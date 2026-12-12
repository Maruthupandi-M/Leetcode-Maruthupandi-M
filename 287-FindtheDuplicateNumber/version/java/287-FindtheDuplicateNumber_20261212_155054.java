// Last updated: 12/12/2026, 15:50:54
1class Solution {
2    public int findDuplicate(int[] nums) {
3        // int n = nums.length;
4        // for(int i=0;i<n;i++){
5        //     for(int j=i+1;j<n;j++){
6        //         if(nums[i]==nums[j]){ 
7        //             return nums[i];
8            
9        //         }
10        //     }
11            
12        // }
13        // return -1;
14        Set<Integer> seen = new HashSet<>();
15        for(int num : nums){
16            if(seen.contains(num))
17                return num;
18            seen.add(num);
19        }
20        return -1;
21        
22    }
23}