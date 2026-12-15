// Last updated: 15/12/2026, 20:33:17
1class Solution {
2    public int thirdMax(int[] nums) {
3        Long first=null;
4        Long second=null;
5        Long third=null;
6        for(int num:nums){
7            long n=num;
8            if(first!=null && n==first||second!=null && n==second||third!=null && n==third){
9                continue;
10            }
11            if(first==null || n>first){
12                third=second;
13                second=first;
14                first=n;
15            }else if(second==null || n>second){
16                third=second;
17                second=n;
18            }else if(third==null || n>third){
19                third=n;
20            }
21        }
22        return third==null? first.intValue():third.intValue();
23    }
24}
25       