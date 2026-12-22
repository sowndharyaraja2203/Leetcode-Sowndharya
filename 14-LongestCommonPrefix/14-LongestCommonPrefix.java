// Last updated: 22/12/2026, 12:08:09
1class Solution {
2    public String longestCommonPrefix(String[] strs) {
3        String prefix=strs[0];
4        for(int i=1;i<strs.length;i++){
5            while(!strs[i].startsWith(prefix)){
6                prefix=prefix.substring(0,prefix.length()-1);
7            }
8            if(prefix.isEmpty()){
9                return "";
10            }
11        }
12        return prefix;
13    }
14}
15      