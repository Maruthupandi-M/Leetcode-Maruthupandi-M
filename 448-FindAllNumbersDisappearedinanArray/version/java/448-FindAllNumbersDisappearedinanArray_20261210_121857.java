// Last updated: 10/12/2026, 12:18:57
1class Solution {
2    public List<Integer> findDisappearedNumbers(int[] nums) {
3       Set<Integer> seen = new HashSet<>();
4       for(int num:nums){
5            seen.add(num);
6       }
7       List<Integer> miss = new ArrayList<>();
8       for(int i=1;i<=nums.length;i++){
9            if(!seen.contains(i)){
10                miss.add(i);
11            }
12       }
13        return  miss;
14    }
15}