class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int [][]cars = new int[position.length][2];
        for(int i = 0;i<position.length;i++){
          cars[i][0] = position[i];
          cars[i][1] = speed[i];
        } 
        Arrays.sort(cars,(a,b)->b[0]-a[0]);
        Stack<Double> stack = new Stack<>();
        int fleet = 0;
        for(int i = 0;i<position.length;i++){
            int pos = cars[i][0];
             int s = cars[i][1];
           double time =(double)(target - pos)/s;
           if(stack.isEmpty()||time > stack.peek()){
            fleet++;
            stack.push(time);
           }
        }
        return fleet;
    }
}
