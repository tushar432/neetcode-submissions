class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int w: stones) {
            pq.offer(w);
        }

        while(pq.size() > 1) {
            int x = pq.poll();
            int y = pq.poll();

            if(x > y) {
                pq.offer(x-y);
            } 
        }

        return pq.size() == 1 ? pq.peek() : 0;

    }
}
