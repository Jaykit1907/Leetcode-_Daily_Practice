class Solution {
    public int climbStairs(int n) {
        
        if(n<=3){
            return n;
        }
        int a=3;
        int b=2;
        int steps=0;
        for(int i=1;i<=n-3;i++){
            steps=a+b;
            b=a;
            a=steps;
        }
        return steps;
    }
}