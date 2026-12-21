// Last updated: 21/12/2026, 12:02:10
1class Solution {
2    public boolean searchMatrix(int[][] matrix, int target) {
3        int m=matrix.length;
4        int n=matrix[0].length;
5        int l=0;
6        int r=m*n-1;
7        while(l<=r){
8            int mid=l+(r-l)/2;
9            int row=mid/n;
10            int col=mid%n;
11            if(matrix[row][col]==target){
12                return true;
13            }else if(matrix[row][col]>target){
14                r=mid-1;
15            }else{
16                l=mid+1;
17            }
18        }
19        return false;
20    }
21}