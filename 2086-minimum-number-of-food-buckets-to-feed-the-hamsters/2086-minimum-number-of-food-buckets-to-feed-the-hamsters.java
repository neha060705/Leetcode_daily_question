class Solution {
    public int minimumBuckets(String h) {
        int ans=0;
        int n=h.length();
        for(int i=0;i<n;i++){
            if(h.charAt(i)=='H'){
                if(i+1<n && h.charAt(i+1)=='.'){
                    ans++;
                    i+=2;
                }
                else if(i-1>=0 && h.charAt(i-1)=='.'){
                    ans++;
                }
                else {return -1;}
            }
        }
        return ans;
    }
}