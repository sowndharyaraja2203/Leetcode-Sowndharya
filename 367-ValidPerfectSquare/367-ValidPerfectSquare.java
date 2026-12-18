// Last updated: 18/12/2026, 11:34:43
1class Solution {
2    public boolean isPerfectSquare(int num) {
3        if(num==0){
4            return true;
5        }
6        for(long i=1;i*i<=num;i++){
7            if(i*i==num){
8                return true;
9            }
10        }
11        return false;
12    }
13}