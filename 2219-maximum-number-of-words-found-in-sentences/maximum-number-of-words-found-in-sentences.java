class Solution {
    public int mostWordsFound(String[] sentences) {
        int max = -1;
        for(String s : sentences){
            int n = s.split("\\s+").length;
            if(n > max) max = n;
        }
        return max;
    }
}