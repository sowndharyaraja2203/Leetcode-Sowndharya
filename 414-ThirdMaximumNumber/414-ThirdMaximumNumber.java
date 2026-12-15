// Last updated: 15/12/2026, 20:25:31
1class Solution {
2    public int thirdMax(int[] nums) {
3        Long first=null,second=null,third=null;
4        for(int num:nums){
5            long n=num;
6            if ((first != null && n == first)||(second != null && n == second) ||(third != null && n == third)) {
7                continue;
8            }
9            if (first == null || n > first) {
10                third = second;
11                second = first;
12                first = n;
13            }else if (second == null || n > second) {
14                third = second;
15                second = n;
16            }else if (third == null || n > third) {
17                third = n;
18            }
19        }
20        return third == null ? first.intValue() : third.intValue();      
21    }
22}