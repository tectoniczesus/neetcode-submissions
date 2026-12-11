class Twitter {
  private class Tweets{
    int id ;
    int time;
     Tweets(int id, int time){
     this.id = id;
     this.time = time;
    }
  }
  private  Map<Integer, List<Tweets>> tweets = new HashMap<>();
  private  Map<Integer, Set<Integer>> follows = new HashMap<>();
  private  int globalTime = 0;

    public Twitter() {
        
    }
    
    public void postTweet(int userId, int tweetId) {
        tweets.computeIfAbsent(userId,K-> new ArrayList<>()).add(new Tweets(tweetId, globalTime++));
    }
    
    public List<Integer> getNewsFeed(int userId) {
        Set<Integer> set = new HashSet<>();
        set.add(userId);
        set.addAll(follows.getOrDefault(userId, Collections.emptySet()));
        List<Tweets> l = new ArrayList<>();
        for(int s: set){
            l.addAll(tweets.getOrDefault(s,Collections.emptyList()));

        }
        l.sort((a,b)-> Integer.compare(b.time,a.time));
        List<Integer> result = new ArrayList<>();
        for(int i = 0;i<Math.min(10,l.size());i++){
            result.add(l.get(i).id);

        }
        return result;
    }
    
    public void follow(int followerId, int followeeId) {
        if(followerId == followeeId) return ;
        follows.computeIfAbsent(followerId,K-> new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        Set<Integer> sources = follows.get(followerId);
        if(sources!=null) sources.remove(followeeId);
    }
}
