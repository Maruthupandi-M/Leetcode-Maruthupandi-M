// Last updated: 14/12/2026, 12:12:20
1class Solution {
2    public int maxScore(String s) {
3        char[] ch = s.toCharArray();
4        int left = 0;
5        int right = 0;
6        int max =0;
7        for(int i=0;i<ch.length;i++){
8            if(ch[i]=='1')
9                right++;
10        }
11        for(int i=0;i<ch.length-1;i++){
12            if(ch[i]=='0')
13                left++;
14            else
15                right--;
16            if(max<left+right)
17                max=right+left;
18        }
19        return max;
20    }
21}