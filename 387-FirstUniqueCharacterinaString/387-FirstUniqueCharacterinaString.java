// Last updated: 22/12/2026, 11:20:35
1class Solution {
2    public int firstUniqChar(String s) {
3        int[] arr=new int[26];
4        for(int i=0;i<s.length();i++){
5            arr[s.charAt(i)-'a']++;
6        }
7        for(int i=0;i<s.length();i++){
8            if(arr[s.charAt(i)-'a']==1){
9                return i;
10            }
11        }
12        return -1;
13    }
14}
15        