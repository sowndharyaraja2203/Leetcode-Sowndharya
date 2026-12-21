// Last updated: 21/12/2026, 22:06:37
1class Solution {
2    public int[] leftRightDifference(int[] nums) {
3        int[] ans=new int[nums.length];
4        int tot=0;
5        for(int i=0;i<nums.length;i++){
6            tot+=nums[i];
7        }
8        int l=0;
9        for(int i=0;i<nums.length;i++){
10            int r=tot-l-nums[i];
11            ans[i]=Math.abs(l-r);
12            l+=nums[i];
13        }
14        return ans;    
15    }
16}