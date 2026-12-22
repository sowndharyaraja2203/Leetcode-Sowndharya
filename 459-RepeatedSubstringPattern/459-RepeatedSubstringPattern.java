// Last updated: 22/12/2026, 15:53:20
1class Solution {
2    public boolean repeatedSubstringPattern(String s) {
3        String d=s+s;
4        return d.substring(1,d.length()-1).contains(s);
5    }
6}
7       