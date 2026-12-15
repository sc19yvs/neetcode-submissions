class Solution {

    public record Pair(double distance, int index) {};

    public int[][] kClosest(int[][] points, int k) {
        // save the distance of each point from origin in 2d array in heap
        // int [] [] -> [distance] [i] - with x1, y1 = 0, 0 
        // for each point in points, calculate this distance and store distance, i in heap
        // if we already have k elements: if next element is closer then poll and add else skip
        // if not k elements yet keep adding
        // can we sort the heap at initialization by using comparator? probably but too complex
        PriorityQueue<Pair> minHeap = new PriorityQueue<>(Comparator.comparingDouble(Pair::distance).reversed());

        int [][] result = new int[k][];

        for(int i=0; i<points.length; i++)  {
            int x1 = 0, y1 = 0;
            int x2 = points[i][0];
            int y2 = points[i][1];
            double distance = Math.sqrt(Math.pow((x1 - x2),2) + Math.pow((y1 - y2),2));
            Pair pair = new Pair(distance, i);
            if (i < k) {
                minHeap.offer(pair);
                continue;
            }
            // only add if distance is closer than kth furthest
            Pair largest = minHeap.peek();

            if (largest.distance > distance) {
                minHeap.poll();
                minHeap.offer(pair);
            }

            
        }

        // put in arraylist
        int i = 0;
        while (minHeap.size() > 0) {
            Pair pair = minHeap.poll();
            result[i] = points[pair.index()];
            i++;
        }

        return result;

    }
}
