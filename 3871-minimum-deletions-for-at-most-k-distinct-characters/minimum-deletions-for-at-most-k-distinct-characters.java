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
        int ans = 0;
        Arrays.sort(chara);
        int i = 0;
        while (fill > k) {
            if (chara[i] != 0) {
                ans += chara[i];
                fill--;
            }
            i++;
        }
        return ans;
    }
}