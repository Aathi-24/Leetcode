class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char c : s.toCharArray()){
            freq[c - 'a']++;
        }
        List<Integer> list = new ArrayList<>();
        for(int i = 0; i < 26; i++){
            if(freq[i] > 0) list.add(freq[i]);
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