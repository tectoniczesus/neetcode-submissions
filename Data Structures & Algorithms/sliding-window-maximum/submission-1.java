class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int result[] = new int[nums.length - k + 1];
        int resultIdx = 0;
        int windSize = k;
        for (int i = 0; i <= nums.length - k; i++) {
            int windIdx = 0;
            int idx = i;
            PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
            while(windIdx<windSize && idx < nums.length){
                pq.add(nums[idx]);
                windIdx++; idx++;
            }
            result[resultIdx] = pq.poll();
            resultIdx++;
        }
     return result;
    }
}
