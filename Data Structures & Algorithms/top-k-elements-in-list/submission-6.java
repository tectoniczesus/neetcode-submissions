class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // add the frequency in hashmap
        // add the keyset into PQ based on frequecy
        // poll the PQ till k 
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i: nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->map.get(b)-map.get(a));
        pq.addAll(map.keySet());
        int[]result = new int[k];
        for(int i = 0;i<k;i++){
            result[i] = pq.poll();
        }

        return result;

    }
}
