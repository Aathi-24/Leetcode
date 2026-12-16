class Solution {
    public String addSpaces(String s, int[] spaces) {
        int n = spaces.length;
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++){
            if(i == 0) sb.append(s.substring(0, spaces[i]));
            else sb.append(s.substring(spaces[i - 1], spaces[i]));
            sb.append(" ");
        }
        sb.append(s.substring(spaces[n - 1], s.length()));
        return sb.toString();
    }
}