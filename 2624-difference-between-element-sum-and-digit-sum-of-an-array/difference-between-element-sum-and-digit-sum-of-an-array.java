class Solution {
    public int differenceOfSum(int[] nums) {
        int x = 0;
        int y = 0;
        for(int i : nums){
            x += i;
            int n = i;
            while(n > 0){
                y += n % 10;
                n /= 10;
            }
        }
        return Math.abs(x - y);
    }
}