// Last updated: 12/7/2026, 1:50:45 PM
1class Solution {
2    public boolean isValid(String s) {
3        Stack <Character> stack=new Stack<>();
4        for(char ch:s.toCharArray()){
5             if(ch=='('|| ch=='{'|| ch=='['){
6                stack.push(ch);
7        }
8        else{
9            if(stack.isEmpty()){
10                return false;
11            }
12             char top=stack.pop();
13             if ((ch == ')' && top != '(')|| (ch == '}' && top != '{') || (ch == ']' && top != '[')) {
14                    return false;
15        }
16
17    }
18}
19return stack.isEmpty();
20    }
21}
22