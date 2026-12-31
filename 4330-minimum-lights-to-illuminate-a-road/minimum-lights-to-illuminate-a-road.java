class Solution {
    public static int minLights(int[] lights) {
        int[] road = new int[lights.length];
        for(int i = 0 ; i < lights.length ; i++){
            int l = 0;
            int r = 0;
            if(lights[i]>0){
                l = Math.max(0, i - lights[i]);
                r = Math.min(lights.length-1, i+lights[i]);
                road[l]++;
                if(r+1<lights.length){
                    road[r+1]--;
                }
            }
        }
        for(int i = 1 ; i < road.length ; i++){
            road[i] = road[i] + road[i-1];
        }
        int count = 0;
        for(int i = 0 ; i < road.length ; i++){
            if(road[i]==0){
                count++;
                for(int j = i ; j < Math.min(road.length, i+3) ; j++){
                    road[j] = 1;
                }
            }
        }
        return count;
    }
}