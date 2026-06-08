class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] res = new int[k];
        HashMap<Integer, Integer> hmap = new HashMap<>();

        for(int n: nums){
            hmap.put(n,hmap.getOrDefault(n,0)+1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> pq = new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));

        for(Map.Entry<Integer, Integer> map:  hmap.entrySet()){
            pq.add(map);
            if(pq.size()>k) pq.poll();
        }
        int i=0;
        while(!pq.isEmpty()){
            res[i++] = pq.poll().getKey();
        }
        return res;
    }
}
