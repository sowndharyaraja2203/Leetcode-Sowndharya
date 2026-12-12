// Last updated: 12/12/2026, 12:20:00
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
20      /*  int totalsum=0;
21        for(int num:nums){
22            totalsum+=num;
23        }
24        int leftsum=0;
25        for(int i=0;i<nums.length;i++){
26            if(leftsum==totalsum-leftsum-nums[i]){
27               return i;  
28            }
29            leftsum+=nums[i];
30        }
31        return -1;
32    }
33}*/