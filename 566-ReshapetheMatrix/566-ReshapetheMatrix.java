// Last updated: 21/12/2026, 12:17:41
1class Solution {
2    public int[][] matrixReshape(int[][] mat, int r, int c) {
3       int m=mat.length;
4       int n=mat[0].length;
5       if(m*n!=r*c){
6        return mat;
7       }
8       int[][] arr=new int[r][c];
9       int k=0;
10       for(int i=0;i<r;i++){
11        for(int j=0;j<c;j++){
12            arr[i][j]=mat[k/n][k%n];
13            k++;
14        }
15       }
16       return arr;
17    }
18}