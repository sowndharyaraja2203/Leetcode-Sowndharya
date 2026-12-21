// Last updated: 21/12/2026, 21:10:57
1class Solution {
2    public int largestAltitude(int[] gain) {
3       int sum=0;
4       int max=0;
5       for(int i=0;i<gain.length;i++){
6        sum+=gain[i];
7        max=Math.max(max,sum);
8       }
9       return max;
10    }
11}