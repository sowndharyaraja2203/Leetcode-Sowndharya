// Last updated: 21/12/2026, 21:52:47
1class Solution {
2    public int maxScore(String s) {
3        int max=0;
4        for(int i=1;i<s.length();i++){
5            int zero=0;
6            int one=0;
7            for(int j=0;j<i;j++){
8                if(s.charAt(j)=='0'){
9                    zero++;
10                }
11            }
12            for(int j=i;j<s.length();j++){
13                if(s.charAt(j)=='1'){
14                    one++;
15                }
16            }
17            max=Math.max(max,zero+one);
18        }
19        return max;
20    }
21}