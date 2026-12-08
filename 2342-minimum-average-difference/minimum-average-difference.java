class Solution {
    public static int minimumAverageDifference(int[] arr) {
        long[] prefix = new long[arr.length];
        prefix[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }
        long ans = Integer.MAX_VALUE;
        int idx = -1;
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                if(ans>Math.abs(prefix[arr.length - 1] / arr.length )){
                    ans = Math.abs(prefix[arr.length - 1] / arr.length );
                    idx = i;
                }
            } else {
                if(ans>Math.abs((prefix[i] / (i + 1)) - ((prefix[arr.length - 1] - prefix[i]) / (arr.length - i - 1)))){
                    ans = Math.abs((prefix[i] / (i + 1)) - ((prefix[arr.length - 1] - prefix[i]) / (arr.length - i - 1)));
                    idx = i;
                }
            }
        }
        return idx;
    }
}