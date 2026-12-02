class Solution {
    long gcd(long a, long b){
        while(b!=0){
            long t= b;
            b= a%b;
            a=t;
        }
        return a;
    }
    public int maxLength(int[] nums) {
        int res=0;
        for(int i=0;i<nums.length;i++){
            long prodVal = nums[i];
            long gcdV = nums[i];
            long lcm= nums[i];
            for(int j=i+1;j<nums.length;j++){
                prodVal = prodVal*nums[j];
                gcdV=gcd(gcdV,nums[j]);
                lcm= (lcm*nums[j])/gcd(lcm,nums[j]);
                if(prodVal > gcdV * lcm){
                    break;
                }
                if(prodVal == gcdV*lcm){
                    res= Math.max(res, j-i+1);
                }
            }
        }
        return res;

        
    }
}