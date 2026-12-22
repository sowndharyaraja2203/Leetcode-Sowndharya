// Last updated: 22/12/2026, 09:17:25
1class Solution {
2    public void reverseString(char[] s) {
3        int l=0;
4        int r=s.length-1;
5        while(l<r){
6            char temp=s[l];
7            s[l]=s[r];
8            s[r]=temp;
9            l++;
10            r--;
11        }
12    }
13}