class Solution {
    public int countStudents(int[] students, int[] sw) {
        Queue<Integer> q1 = new ArrayDeque<>();
        for(int i : students){
            q1.offer(i);
        }
        int i = 0;
        int n = 0;
        int count = 0;
        while(!q1.isEmpty() && count <= sw.length){
            if(q1.peek() == sw[i]){
                count = 0;
                q1.poll();
                n++;
                i++;
            }
            else{
                int num = q1.poll();
                q1.offer(num);
                count++;
            }
        }
        return students.length - n;
    }
}