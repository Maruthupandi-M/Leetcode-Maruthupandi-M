// Last updated: 08/12/2026, 14:35:02
1class Solution {
2    public boolean isValid(String s) {
3        Stack<Character> stack = new Stack<>();
4        int n = s.length();
5        for(int i=0;i<n;i++){
6            char curr = s.charAt(i);
7            if(curr=='(' || curr=='[' || curr=='{')
8                stack.push(curr);
9            else{
10                if(stack.isEmpty())
11                    return false;
12                char top = stack.pop();
13                if(curr==')' && top!='(' || curr==']' && top!='[' || curr=='}' && top!='{')
14                    return false;
15            }
16        }
17        return stack.isEmpty();
18    }
19}