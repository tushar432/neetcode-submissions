class Solution {
    public int[][] kClosest(int[][] points, int k) {
        
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> (Double.compare(b.distance, a.distance)));

        for(int[] c : points) {
            pq.offer(new Pair(c[0],c[1],(double)(Math.sqrt(c[0] * c[0] + c[1] * c[1]))));

            if(pq.size() > k) {
                pq.poll();
            }
        }

        int[][] result = new int[k][2];
int i= 0;
        while(!pq.isEmpty()) {
            Pair p = pq.poll();
            result[i][0] = p.x;
result[i][1] = p.y;
i++;
        }

        return result;

    }

    class Pair {
        int x;
        int y;
        double distance;

        Pair(int x, int y, double d) {
            this.x = x;
            this.y = y;
            this.distance = d;
        }
    } 
}
