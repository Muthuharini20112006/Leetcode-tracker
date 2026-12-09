// Last updated: 12/9/2026, 12:26:06 PM
1class Solution {
2    public int search(int[] nums, int target) {
3        int l=0;
4        int mid=0;
5        int r=nums.length-1;
6        while(l<=r){
7            mid=l+(r-l)/2;
8        if(nums[mid]==target){
9            return mid;
10        }
11        else if(nums[mid]<target){
12            l=mid+1;
13        }
14        else{
15            r=mid-1;
16        }
17        }
18        return -1;
19            }
20}