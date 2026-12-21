// Last updated: 21/12/2026, 22:02:30
1class Solution {
2    public int findMiddleIndex(int[] nums) {
3        int tot=0;
4        for(int i=0;i<nums.length;i++){
5            tot+=nums[i];
6        }
7        int l=0;
8        for(int i=0;i<nums.length;i++){
9            int r=tot-l-nums[i];
10            if(l==r){
11                return i;
12            }
13            l+=nums[i];
14        }
15        return -1;
16    }
17}