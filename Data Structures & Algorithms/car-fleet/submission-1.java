class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
         int [][]arr = new int[position.length][2];
         for (int i = 0; i < position.length; i++) {
          arr[i][0] = position[i];
          arr[i][1] = speed[i];
         }   

         int fleet = 0;
         double prevItem = 0;
         Arrays.sort(arr, (a,b)->b[0]-a[0]);//ascending sorted
         for (int i = 0; i < position.length; i++) {
          int p = arr[i][0]; // 4
          int s = arr[i][1];//2

          double time = (double)(target - p)/s;
            if(time > prevItem){
              fleet++;
              prevItem = time;
            }
         }
        return fleet;
    }
}
