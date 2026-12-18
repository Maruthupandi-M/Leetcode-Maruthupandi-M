// Last updated: 18/12/2026, 10:06:19
1class Solution {
2    public int romanToInt(String s) {
3        int total = 0;
4        for(int i=0;i<s.length();i++){
5            int current = getValue(s.charAt(i));
6            if(i+1<s.length() && current<getValue(s.charAt(i+1)))
7                total = total-current;
8            else
9                total = total+current;
10        }
11        return total;
12    }
13        private int getValue(char c){
14            switch(c){
15                case 'I' : return 1;
16                case 'V' : return 5;
17                case 'X' : return 10;
18                case 'L' : return 50;
19                case 'C' : return 100;
20                case 'D' : return 500;
21                case 'M' : return 1000;
22                default : return 0;
23            }
24        }
25    
26}