class Solution {
    public int maxProduct(String[] words) {
        int res = 0;
        int[] masks = new int[words.length];
        for(int i = 0; i < words.length; i++){
            int mask = 0;
            for(char c : words[i].toCharArray()){
                mask = mask | (1 << (c - 'a'));
            }
            masks[i] = mask;
        }
        for(int i = 0; i < masks.length - 1; i++){
            for(int j = i + 1; j < masks.length; j++){
                if((masks[i] & masks[j]) == 0){
                    int prod = words[i].length() * words[j].length();
                    if(prod > res) res = prod;
                }
            }
        }
        return res;
    }
}