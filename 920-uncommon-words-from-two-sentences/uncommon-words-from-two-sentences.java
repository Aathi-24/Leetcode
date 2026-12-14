class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        String[] w1 = s1.split("\\s+");
        String[] w2 = s2.split("\\s+");
        Map<String,Integer> map = new HashMap<>();
        for(String s : w1){
            map.put(s, map.getOrDefault(s,0) + 1);
        }
        for(String s : w2){
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        String res = "";
        for(String s : map.keySet()){
            if(map.get(s) == 1) res += s;
            res += " ";
        }
        return (res.trim().length() == 0) ? new String[]{} : res.trim().split("\\s+");
    }
}