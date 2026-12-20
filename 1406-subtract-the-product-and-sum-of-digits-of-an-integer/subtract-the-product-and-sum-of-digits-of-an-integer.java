class Solution {
    public int subtractProductAndSum(int n) {
        int pro =1;
        int sum = 0;
        while(n>0){
            int v = n%10;
            pro *= v;
            sum += v;
            n=n/10;
        }
        int res = pro - sum;
        return res;
    }
}