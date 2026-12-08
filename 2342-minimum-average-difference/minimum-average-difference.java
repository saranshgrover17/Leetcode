class Solution {
    public static int minimumAverageDifference(int[] arr) {
        long total = 0;
        int idx = -1;
        for(int i = 0 ; i < arr.length ; i++){
            total += arr[i];
        }

        long left = 0;
        long right = 0;
        long ans = Integer.MAX_VALUE;

        for(int i = 0 ; i < arr.length ; i++){
            left += arr[i];
            right = total - left;
            if(i!=arr.length-1){
                if(Math.abs(((left)/(i+1))-(total-left)/(arr.length-i-1))<ans){
                    ans = Math.abs(((left)/(i+1))-(total-left)/(arr.length-i-1));
                    idx = i;
                }
            }
            else{
                if(Math.abs(left/(arr.length))<ans){
                    ans = Math.abs(left/arr.length-1);
                    idx = i;
                }
            }
        }
        return idx;
    }
}