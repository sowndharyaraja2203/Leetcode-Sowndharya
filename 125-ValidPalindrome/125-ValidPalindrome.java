// Last updated: 22/12/2026, 10:05:01
1class Solution {
2    public boolean isPalindrome(String s) {
3       int l=0;
4       int r=s.length()-1;
5       while(l<r){
6        if(!Character.isLetterOrDigit(s.charAt(l))){
7            l++;
8        }else if(!Character.isLetterOrDigit(s.charAt(r))){
9            r--;
10        }else{
11            if(Character.toLowerCase(s.charAt(l))!=Character.toLowerCase(s.charAt(r))){
12                return false;
13            }
14        l++;
15        r--;
16       }
17       }
18       return true;
19    }
20}