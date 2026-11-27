class Solution {
    public int lastStoneWeight(int[] stones) {
         PriorityQueue<Integer> queue = new PriorityQueue<>((a,b)-> b-a);
    for (int i : stones) {
      queue.add(i);
    }

    //System.out.println(queue);
    while(queue.size()>1){
      int one = queue.poll();
      int two = queue.poll();
      int ans = one-two;
      if(ans>0){
        queue.add(ans);
      }
      
    }
    if(queue.isEmpty()) return 0;

 return queue.peek();
    
    }
}
