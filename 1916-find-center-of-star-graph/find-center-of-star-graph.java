class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int[] arr : edges){
            map.put(arr[0], map.getOrDefault(arr[0], 0) + 1);
            map.put(arr[1], map.getOrDefault(arr[1], 0) + 1);
        }
        int target = edges.length;
        for(int i : map.keySet()){
            if(map.get(i) == target) return i;
        }
        return -1;
    }
}