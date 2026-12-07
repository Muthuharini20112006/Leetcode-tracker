// Last updated: 12/7/2026, 10:03:54 AM
1class Solution {
2    public int fib(int n) {
3        
4        if(n==0|| n==1)
5            return n;
6
7        int a=0,b=1,c=0;
8        for(int i=2;i<=n;i++){
9            c=a+b;
10            a=b;
11            b=c;
12        }
13        return c;
14    
15
16}
17}