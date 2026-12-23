class Solution {
    public static int minDeletion(String s, int k) {
        int[] chara = new int[26];
        for (int i = 0; i < s.length(); i++) {
            chara[s.charAt(i) - 'a']++;
        }
        int fill = 0;
        for (int i = 0; i < chara.length; i++) {
            if (chara[i] != 0) {
                fill++;
            }
        }
        if(fill<=k){
            return 0;
        }
        int ans = 0;
        Arrays.sort(chara);
        int i = 0;
        while (i<=25&&fill != k) {
            if (chara[i] != 0) {
                ans += chara[i];
                fill--;
            }
            i++;
        }
        return ans;
    }
}