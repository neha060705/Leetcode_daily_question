class Solution {
    public long maxProduct(int[] nums) {
       
        int n=nums.length;
        int max=0;
        int smax=0;
        for(int i=0;i<n;i++){
            int c=Math.abs(nums[i]);
            if(c>max){
                smax=max;
            max=c;
            }
            else if(c>smax ){
                smax= c;
            } 
            
        }
        return (long)max*smax*100000;
        
    }
}