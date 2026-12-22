// Last updated: 22/12/2026, 12:29:08
1class Solution {
2    public int longestPalindrome(String s) {
3        int[] arr=new int[128];
4        for(int i=0;i<s.length();i++){
5            arr[s.charAt(i)]++;
6        }
7        int c=0;
8        for(int i=0;i<128;i++){
9            c=c+(arr[i]/2)*2;
10        }
11            if(c<s.length()){
12                c++;
13            }
14        return c;        
15    }
16}