// Last updated: 12/7/2026, 3:00:56 PM
1class Solution {
2    public double myPow(double x, int n) {
3        // long N = n;
4
5        // if (N < 0) {
6        //     x = 1 / x;
7        //     N = -N;
8        // }
9
10        // double result = 1;
11
12        // while (N > 0) {
13        //     if (N % 2 == 1)
14        //         result *= x;
15
16        //     x *= x;
17        //     N /= 2;
18        // }
19
20        return Math.pow(x,n);
21    }
22}