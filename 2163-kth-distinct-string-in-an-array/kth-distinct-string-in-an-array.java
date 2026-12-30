class Solution {
    public static String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> mpp = new LinkedHashMap<>();
        for(int i = 0 ; i < arr.length ; i++){
            mpp.put(arr[i], mpp.getOrDefault(arr[i], 0)+1);
        }
        if(mpp.size()<k){
            return "";
        }
        int count = 0 ;
        for(String key : mpp.keySet()){
            if(mpp.get(key)==1){
                count++;
            }
            if(count == k){
                return key;
            }
        }
        return "";
    }
}