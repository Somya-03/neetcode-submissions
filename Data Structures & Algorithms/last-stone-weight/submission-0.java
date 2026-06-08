class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        for(int n: stones){
            pq.add(n);
        }
        int k;
        while(pq.size()>1){
            int i = pq.poll();
            int j = pq.poll();
            if(i==j){
                continue;
            } 
            k = i<j?j-i:i-j;
            pq.add(k);
        }
        if(pq.isEmpty()) return 0;
        return pq.poll();
    }
}
