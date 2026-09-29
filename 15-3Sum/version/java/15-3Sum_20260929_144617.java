// Last updated: 9/29/2026, 2:46:17 PM
1
2import java.util.*;
3
4class Solution {
5    public List<List<Integer>> threeSum(int[] nums) {
6
7        List<List<Integer>> result = new ArrayList<>();
8
9        Arrays.sort(nums);
10
11        for (int i = 0; i < nums.length - 2; i++) {
12
13            // Skip duplicate first elements
14            if (i > 0 && nums[i] == nums[i - 1]) {
15                continue;
16            }
17
18            int left = i + 1;
19            int right = nums.length - 1;
20
21            while (left < right) {
22
23                int sum = nums[i] + nums[left] + nums[right];
24
25                if (sum == 0) {
26
27                    result.add(Arrays.asList(
28                        nums[i],
29                        nums[left],
30                        nums[right]
31                    ));
32
33                    left++;
34                    right--;
35
36                    // Skip duplicates
37                    while (left < right && nums[left] == nums[left - 1]) {
38                        left++;
39                    }
40
41                    while (left < right && nums[right] == nums[right + 1]) {
42                        right--;
43                    }
44
45                }
46                else if (sum < 0) {
47                    left++;
48                }
49                else {
50                    right--;
51                }
52            }
53        }
54
55        return result;
56    }
57}
58