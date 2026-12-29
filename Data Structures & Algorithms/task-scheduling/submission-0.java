class Solution {
    public int leastInterval(char[] tasks, int n) {

        PriorityQueue<Integer> available = new PriorityQueue<>(Collections.reverseOrder());
        int[] frequency = new int[26];
        Queue<int[]> unavailable = new ArrayDeque<>(); //{remaining, readyTime} where readyTime = time + n + 1

        for (char c: tasks) frequency[c - 'A']++;

        for (int f : frequency) {
            if (f > 0) available.offer(f);
        }
        int time = 0;

        while (!unavailable.isEmpty() || !available.isEmpty()) {
            if (!unavailable.isEmpty() && unavailable.peek()[1] == time) {
                available.offer(unavailable.poll()[0]);
            }
            if (!available.isEmpty()){
                int remaining = available.poll() - 1;
                if (remaining > 0) {
                    unavailable.offer(new int[]{remaining, time + n + 1});
                }
            }
            time++;
        }

        return time;


    }
}
