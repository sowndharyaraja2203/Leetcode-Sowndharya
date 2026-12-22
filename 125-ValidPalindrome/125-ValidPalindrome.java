// Last updated: 22/12/2026, 09:40:29
1class Solution {
2    public boolean isPalindrome(String s) {
3       int l=0;
4       int r=s.length()-1;
5       while(l<r){
6        if(!Character.isLetterOrDigit(s.charAt(l))){
7            l++;
8
9        }else if(!Character.isLetterOrDigit(s.charAt(r))){
10            r--;
11        }else{
12            if(Character.toLowerCase(s.charAt(l))!=Character.toLowerCase(s.charAt(r))){
13                return false;
14            }
15            l++;
16            r--;
17        }
18       }
19       return true;
20    }
21}