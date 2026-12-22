class Solution {
    public int distributeCandies(int[] candy) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i : candy){
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        int n = candy.length / 2;
        return (map.size() < n) ? map.size() : n;
    }
}