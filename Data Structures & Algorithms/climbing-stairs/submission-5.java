class Solution {
    static HashMap<Integer,Integer> map = new HashMap<>();
    public   int climbStairs(int n) {
       
        if(map.containsKey(n)){
            return map.get(n);
        }
        if(n<=2){
            return n;
        }
        int result = climbStairs(n-1) + climbStairs(n-2);
        map.put(n,result);
        return result;
    }
}
