class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int count = 0;
        while(tickets[k] != 0){
            for(int i = 0; i < tickets.length; i++){
                if(tickets[k] == 0) break;
                else if(tickets[i] == 0) continue;
                else{
                    tickets[i] -= 1;
                    count++;
                }
            }
        }
        return count;
    }
}