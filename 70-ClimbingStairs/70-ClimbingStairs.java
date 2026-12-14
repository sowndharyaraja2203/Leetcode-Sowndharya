// Last updated: 14/12/2026, 20:39:35
1class Solution {
2    public int climbStairs(int n) {
3        if(n<=2){
4            return n;
5        }
6        int a=1,b=2;
7        for(int i=3;i<=n;i++){
8            int c=a+b;
9            a=b;
10            b=c;
11        }
12        return b;
13    }
14}
15        /*if(n==0||n==1){
16            return 1;
17        }
18        if(n==0 || n==1){
19        return 1;
20    }
21    int dp[]=new int[n+1];
22    dp[0]=dp[1]=1;
23    for(int i=2;i<=n;i++){
24        dp[i]=dp[i-1]+dp[i-2];
25    }
26    return dp[n];        
27    }
28}*/