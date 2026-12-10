// Last updated: 10/12/2026, 14:06:09
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        char[] ch=s.toCharArray();
4        char[] ch1=t.toCharArray();
5        Arrays.sort(ch);
6        Arrays.sort(ch1);
7        for(int i=0;i<s.length();i++){
8            if(ch[i]!=ch1[i]||s.length()!=t.length()){
9                return false;
10            }
11        }
12        return true;
13    }
14}
15      