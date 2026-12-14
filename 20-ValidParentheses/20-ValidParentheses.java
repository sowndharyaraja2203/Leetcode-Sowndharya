// Last updated: 14/12/2026, 21:41:19
1class Solution {
2    public boolean isValid(String s) {
3        Stack<Character> stack=new Stack<>();
4        for(int i=0;i<s.length();i++){
5            char ch=s.charAt(i);
6            if(ch=='('||ch=='['||ch=='{'){
7                stack.push(ch);
8            }else{
9                if(stack.isEmpty()){
10                    return false;
11                }
12                char top=stack.pop();
13                if(ch==')' && top!='('||ch==']'&& top!='['||ch=='}'&&top!='{'){
14                    return false;
15                }
16            }
17        }
18        return stack.isEmpty();
19    }
20}
21       