// Last updated: 21/12/2026, 21:44:45
1class Solution {
2    public int minStartValue(int[] nums) {
3        int sum=0;
4        int min=0;
5        for(int i=0;i<nums.length;i++){
6            sum+=nums[i];
7            min=Math.min(min,sum);
8        }
9        return 1-min;        
10    }
11}