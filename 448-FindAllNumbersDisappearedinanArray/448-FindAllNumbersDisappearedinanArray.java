// Last updated: 15/12/2026, 20:55:23
1class Solution {
2    public List<Integer> findDisappearedNumbers(int[] nums) {
3        int n=nums.length;
4        int[] arr=new int[n+1];
5        for(int i=0;i<n;i++){
6            arr[nums[i]]++;
7        }
8        List<Integer> res=new ArrayList<>();
9        for(int i=1;i<=n;i++){
10            if(arr[i]==0){
11                res.add(i);
12            }
13        }  
14        return res;
15    }
16}