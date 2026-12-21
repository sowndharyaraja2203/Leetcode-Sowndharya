// Last updated: 21/12/2026, 22:13:23
1class Solution {
2    public int maximumPopulation(int[][] logs) {
3        int[] arr=new int[101];
4        for(int i=0;i<logs.length;i++){
5            int b=logs[i][0];
6            int d=logs[i][1];
7            arr[b-1950]++;
8            arr[d-1950]--;
9        }
10        int count=0;
11        int max=0;
12        int year=1950;
13        for(int i=0;i<101;i++){
14            count+=arr[i];
15            if(count>max){
16                max=count;
17                year=1950+i;
18            }
19        }
20        return year;        
21    }
22}