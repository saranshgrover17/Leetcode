class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> mpp = new HashMap<>();
        for(int i = 0 ; i < edges.length ; i++){
            for(int j = 0 ; j < edges[0].length ; j++){
                mpp.put(edges[i][j],mpp.getOrDefault(edges[i][j], 0)+1);
            }
        }
        int count = Integer.MIN_VALUE;
        int ans = Integer.MIN_VALUE;
        for(int key : mpp.keySet()){
            if(count<mpp.get(key)){
                count = mpp.get(key);
                ans = key;
            }
        }
        return ans;
    }
}