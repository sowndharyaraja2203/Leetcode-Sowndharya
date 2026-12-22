// Last updated: 22/12/2026, 10:58:30
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        char[] c=s.toCharArray();
4        char[] c1=t.toCharArray();
5        Arrays.sort(c);
6        Arrays.sort(c1);
7        for(int i=0;i<s.length();i++){
8            if(c[i]!=c1[i]||s.length()!=t.length()){
9                return false;
10            }
11        }
12        return true;
13    }
14}
15    