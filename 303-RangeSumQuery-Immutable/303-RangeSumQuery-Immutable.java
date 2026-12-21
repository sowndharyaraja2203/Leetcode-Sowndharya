// Last updated: 21/12/2026, 20:48:29
1class NumArray {
2    private int[] prefix;
3    public NumArray(int[] nums) {
4        prefix=new int[nums.length];
5        prefix[0]=nums[0];
6        for(int i=1;i<nums.length;i++){
7            prefix[i]=prefix[i-1]+nums[i];
8        }
9    }
10    public int sumRange(int left, int right) {
11        if(left==0){
12            return prefix[right];
13        }
14        return prefix[right]-prefix[left-1];
15    }
16}
17
18/**
19 * Your NumArray object will be instantiated and called as such:
20 * NumArray obj = new NumArray(nums);
21 * int param_1 = obj.sumRange(left,right);
22 */