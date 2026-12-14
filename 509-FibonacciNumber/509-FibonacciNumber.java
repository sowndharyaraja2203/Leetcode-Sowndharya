// Last updated: 14/12/2026, 20:30:05
1class Solution {
2    public int fib(int n) {
3        if(n<2){
4            return n;
5        }
6        int a=0,b=1;
7        for(int i=2;i<=n;i++){
8            int temp=a+b;
9            a=b;
10            b=temp;
11        }
12        return b;
13    }
14}
15       