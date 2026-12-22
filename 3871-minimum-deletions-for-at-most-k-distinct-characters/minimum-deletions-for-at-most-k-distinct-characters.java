class Solution {
    public int minDeletion(String s, int k) {
        List<Integer> list = new ArrayList<>();
        int[] freq = new int[26];
        for(char c : s.toCharArray()){
            freq[c - 'a']++;
        }
        for(int i : freq){
            if(i > 0) list.add(i);
        }
        Collections.sort(list);
        int d = list.size() - k;
        if(d <= 0) return 0;
        int count = 0;
        for(int i = 0; i < d; i++){
            count += list.get(i);
        }
        return count;
    }
}