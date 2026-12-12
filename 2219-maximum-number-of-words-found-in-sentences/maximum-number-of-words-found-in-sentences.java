class Solution {
    public int mostWordsFound(String[] sentences) {
        int max = -1;
        for(String s : sentences){
            int n = 1;
            for(char c : s.toCharArray()){
                if(c == ' ') n++;
            }
            if(n > max) max = n;
        }
        return max;
    }
}