class Solution {
    public int countLargestGroup(int n) {
        Map<Integer,Integer> map = new HashMap<>();
        int max = 0;
        for(int i = 1; i <= n; i++){
            int sum = 0;
            int num = i;
            while(num > 0){
                sum += num % 10;
                num /= 10;
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
            if(map.get(sum) > max){
                max = map.get(sum);
            }
        }
        int res = 0;
        for(int i : map.keySet()){
            if(map.get(i) == max) res++;
        }
        return res;
    }
}