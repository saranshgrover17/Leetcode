class Solution {
    public static int findCenter(int[][] edges) {
        int max = Integer.MIN_VALUE;
        for(int i = 0 ; i < edges.length ; i++){
            for(int j = 0 ; j < edges[0].length ; j++){
                if(max<edges[i][j]){
                    max = edges[i][j];
                }
            }
        }
        int[] nums = new int[max+1];
        for(int i = 0 ; i < edges.length ; i++){
            for(int j = 0 ; j < edges[0].length ; j++){
                nums[edges[i][j]]++;
            }
        }
        int ans = 0;
        int count = Integer.MIN_VALUE;
        for(int i = 0 ; i < nums.length ; i++){
            if(count<nums[i]){
                count = nums[i];
                ans = i;
            }
        }
        return ans;
    }
}