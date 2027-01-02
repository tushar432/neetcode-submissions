class Solution {
    public int leastInterval(char[] tasks, int n) {
        
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> Integer.compare(b.frq,a.frq));

        int[] frequency = new int[26];

        for(char c : tasks) {
            frequency[c - 'A']++;
        }

        for(int i = 0; i<26; i++) {
            if(frequency[i] > 0) {
                pq.offer(new Pair(i,frequency[i]));
            }
        }


        int processed = 0;

        Queue<Pair> queue = new LinkedList<>();

        int result = 0;

        while(processed != tasks.length) {

            int cycle = n + 1;

            while(!pq.isEmpty() && cycle > 0) {
                queue.offer(pq.poll());
                cycle--;
            }

            while(!queue.isEmpty()) {
                Pair process = queue.poll();

                if(process.frq - 1 > 0) {
                    process.frq--;
                    pq.offer(process);
                }

                processed++;
                result++;
            }

            if (!pq.isEmpty() && cycle > 0) {
                result += cycle;
            }

        }

        return result;

    }

    class Pair {
        int c;
        int frq;

        Pair(int c, int frq) {
            this.c = c;
            this.frq = frq;
        }
    }
}
