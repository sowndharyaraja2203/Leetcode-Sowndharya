// Last updated: 12/12/2026, 12:20:20
1class Solution {
2    public int pivotIndex(int[] nums) {
3        int tot=0;
4        for(int i=0;i<nums.length;i++){
5            tot+=nums[i];
6        }
7        int left=0;
8        int index=-1;
9        for(int i=0;i<nums.length;i++){
10            int right=tot-left-nums[i];
11            if(left==right){
12                index=i;
13                break;
14            }
15            left=left+nums[i];
16        }
17        return index;
18    }
19}
20    