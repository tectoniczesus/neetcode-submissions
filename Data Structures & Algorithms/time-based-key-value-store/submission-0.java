class TimeMap {
   Map<String,List<Pair>> map;
   class Pair{
    int timestamp;
    String value;

    public Pair(String value, int timestamp){
        this.value = value;
        this.timestamp = timestamp;
    }
   }
    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        map.putIfAbsent(key,new ArrayList<>());
        map.get(key).add(new Pair(value,timestamp));
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)){
            return "";
        }
        List<Pair> list = map.get(key);
        int l = 0;
        int r = list.size()-1;
        int ans = -1;
        while(l<=r){
           int mid = (r+l)/2;
           if(list.get(mid).timestamp<=timestamp){
            ans= mid;
            l = mid+1;
           }else{
            r = mid-1;
           }
        }
        if(ans==-1){
            return "";
        }

        return list.get(ans).value;
    }
}
