// Last updated: 14/12/2026, 20:52:35
1class Solution {
2    public int maxProfit(int[] prices) {
3        int minPrice=prices[0];
4        int maxProfit=0;
5        for(int i=1;i<prices.length;i++){
6            if(prices[i]<minPrice){
7                minPrice=prices[i];
8            }else{
9                int profit=prices[i]-minPrice;
10                maxProfit=Math.max(maxProfit,profit);
11            }
12        }
13        return maxProfit;
14    }
15}
16     /*   int minPrice=prices[0];
17        int maxProfit=0;
18        for(int i=1;i<prices.length;i++){
19            if(prices[i]<minPrice){
20                minPrice=prices[i];
21            }else{
22                int profit=prices[i]-minPrice;
23                maxProfit=Math.max(maxProfit,profit);
24            }
25        }
26        return maxProfit;
27    }
28}*/