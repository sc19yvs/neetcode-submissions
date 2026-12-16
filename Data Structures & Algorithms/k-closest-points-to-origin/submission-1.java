class Solution {
    // k closest - top k points with the smallest distance
    // heap where smallest distance at the top
    // first calculate distance for each point, store them as distance, index pairs
    // Pair(double distance, int index) {}
    // Lastly return an array int[][] return where we loop through heap and store points[index]

    //public record Pair(double distance, int index) {};

    public int[][] kClosest(int[][] points, int k) {
        
        PriorityQueue<int[]> minDistance = new PriorityQueue<>((a,b) -> Integer.compare(b[0], a[0]));
        int[][] returned = new int[k][2];

        for (int i=0; i<points.length; i++) {
            // calculate distance
            int x1 = 0, y1 = 0;
            int x2 = points[i][0];
            int y2 = points[i][1];
            int distance = ((x1-x2) * (x1-x2)) + ((y1-y2) * (y1-y2));
            int[] pair = new int[]{distance, i};
            // add if we don't a;ready have k elements
            if (i < k) {
                minDistance.offer(pair);
            }
            // if we already have k elements, check if it's closer than the farthest
            else {
                int[] furthest = minDistance.peek();
                if (distance < furthest[0]) {
                    minDistance.poll();
                    minDistance.offer(pair);
                }
            }
        }

        // to return[][]    
        int index = 0;
        while (!minDistance.isEmpty()) {
            int[] got = minDistance.poll();
            returned[index] = points[got[1]];
            index++;
        }

        return returned;
    }
}
