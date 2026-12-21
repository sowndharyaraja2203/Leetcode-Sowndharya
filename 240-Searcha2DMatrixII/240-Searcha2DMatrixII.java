// Last updated: 21/12/2026, 12:05:41
1class Solution {
2    public boolean searchMatrix(int[][] matrix, int target) {
3        int m=matrix.length;
4        int n=matrix[0].length;
5        int i=0;
6        int j=n-1;
7        while(i<m&&j>=0){
8            if(matrix[i][j]==target){
9                return true;
10            }else if(matrix[i][j]>target){
11                j--;
12            }else{
13                i++;
14            }
15        }
16        return false;        
17    }
18}