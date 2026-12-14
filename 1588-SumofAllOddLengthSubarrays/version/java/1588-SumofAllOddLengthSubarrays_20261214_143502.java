// Last updated: 14/12/2026, 14:35:02
1class Solution {
2    public int sumOddLengthSubarrays(int[] arr) {
3        int n = arr.length;
4        int total =0;
5        for(int i=0;i<n;i++){
6            int currsum = 0;
7            for(int j=i;j<n;j++){
8                currsum+=arr[j];
9                int len = j-i+1;
10                if(len%2!=0)
11                    total+=currsum;
12            }
13        }
14        return total;
15    }
16}