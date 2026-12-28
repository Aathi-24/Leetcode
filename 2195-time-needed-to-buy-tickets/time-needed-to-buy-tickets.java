class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<int[]> queue = new ArrayDeque<>();
        int count = 0;
        for(int i = 0; i < tickets.length; i++){
            int[] arr = new int[2];
            arr[0] = tickets[i];
            arr[1] = i;
            queue.offer(arr);
        }
        while(!queue.isEmpty()){
            count++;
            if(queue.peek()[1] == k && queue.peek()[0] == 1) break;
            int n = queue.peek()[0];
            int[] temp = queue.poll();
            temp[0] = n - 1;
            if(temp[0] != 0) queue.offer(temp);
        }
        return count;
    }
}