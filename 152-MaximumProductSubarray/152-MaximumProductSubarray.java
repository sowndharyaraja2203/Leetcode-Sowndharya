// Last updated: 15/12/2026, 11:19:17
1class Solution {
2    public int maxProduct(int[] nums) {
3        int max=nums[0];
4        int min=nums[0];
5        int ans=nums[0];
6        for(int i=1;i<nums.length;i++){
7            if(nums[i]<0){
8                int temp=max;
9                max=min;
10                min=temp;
11            }
12            max=Math.max(nums[i],max*nums[i]);
13            min=Math.min(nums[i],min*nums[i]);
14            ans=Math.max(ans,max);
15        }
16        return ans;
17    }
18}
19    /*    int curMax = nums[0], curMin = nums[0], result = nums[0];
20        for (int i = 1; i < nums.length; i++) {
21            int num = nums[i];
22            int temp = curMax;
23            curMax = Math.max(num, Math.max(num * curMax, num * curMin));
24            curMin = Math.min(num, Math.min(num * temp, num * curMin));
25            result = Math.max(result, curMax);
26        }
27        return result;        
28    }
29}*/