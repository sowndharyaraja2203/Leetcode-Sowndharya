// Last updated: 15/12/2026, 21:14:23
1class Solution {
2    public int missingNumber(int[] nums) {
3        int sum=0;
4        for(int i=0;i<nums.length;i++){
5            sum+=nums[i];
6        }
7        int total=nums.length*(nums.length+1)/2;
8        int miss=total-sum;
9        return miss;
10    }
11}
12        