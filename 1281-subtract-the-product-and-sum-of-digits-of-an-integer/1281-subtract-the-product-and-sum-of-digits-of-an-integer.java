class Solution {
    public int subtractProductAndSum(int n) {

        int rem=0;
        int sum=0;
        int product=1;
        while(n!=0){
            int digit=n%10;
            product=product*digit;
            sum+=digit;
            n=n/10;
        }
        return product-sum;
    }
}