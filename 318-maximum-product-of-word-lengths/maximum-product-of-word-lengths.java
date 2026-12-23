class Solution {
    public int maxProduct(String[] words) {
        int res = 0;
        for(int i = 0; i < words.length - 1; i++){
            for(int j = i + 1; j < words.length; j++){
                if(common(words[i], words[j])){
                    int prod = words[i].length() * words[j].length();
                    if(prod > res) res = prod;
                }
            }
        }
        return res;
    }

    public boolean common(String s1, String s2){
        int mask1 = 0;
        int mask2 = 0;
        for(char c : s1.toCharArray()){
            mask1 = mask1 | (1 << (c - 'a'));
        }
        for(char c : s2.toCharArray()){
            mask2 = mask2 | (1 << (c - 'a'));
        }
        if((mask1 & mask2) != 0) return false;
        return true;
    }
}