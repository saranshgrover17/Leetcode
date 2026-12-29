class Solution {
    public static int bulbSwitch(int n) {
            if(n==0){
                return 0;
            }
            if(n==1){
                return 1;
            }
            int ans = 0;
            for(long i = 1 ; i*i <= n ; i++){
                ans++;
            }
        return ans;
    }
}