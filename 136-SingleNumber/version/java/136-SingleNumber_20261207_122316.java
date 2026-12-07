// Last updated: 12/7/2026, 12:23:16 PM
1class Solution {
2    public int singleNumber(int[] nums) {
3        int i;
4        int res=0;
5        for( i=0;i<nums.length;i++)
6        {
7            res=res^nums[i];
8        }
9        return res;
10    }
11}