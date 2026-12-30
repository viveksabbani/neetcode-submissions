class Twitter {
    private Map<Integer, List<List<Integer>>> userTweets;
    private Map<Integer,Set<Integer>> following;
    private int time;
    public Twitter() {
        time=0;
        userTweets = new HashMap<>();
        following = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        time+=1;
        List<List<Integer>> curList = userTweets.getOrDefault(userId,new LinkedList<>());
        ArrayList<Integer> temp = new ArrayList<>();
        temp.add(tweetId);
        temp.add(time);
        curList.add(temp);
        userTweets.put(userId,curList);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        Set<Integer> fPeople = following.getOrDefault(userId,new HashSet<>());
        fPeople.add(userId);
        List<Integer> result = new LinkedList<>();
        if(fPeople.size()!=0){
            PriorityQueue<List<Integer>> maxHeap = new PriorityQueue<>((a,b)->b.get(1)-a.get(1));
            for(Integer user: fPeople){
                List<List<Integer>> curUserTweets = userTweets.getOrDefault(user,new LinkedList<>());
                for(List<Integer> tweet: curUserTweets){
                    maxHeap.add(tweet);
                    // System.out.println("UserId: "+user+ ", Tweet: "+tweet.get(0));
                }
            }
            int count = 10;
            while(!maxHeap.isEmpty() && count-->0){
                result.add(maxHeap.poll().get(0));
            }
        }
        return result;
    }
    
    public void follow(int followerId, int followeeId) {
        // if(following.containsKey(followerId)){
        // }
        Set<Integer> people = following.getOrDefault(followerId,new HashSet<>());
        people.add(followeeId);
        following.put(followerId,people);
        // System.out.println("User: "+followerId+ " is following "+following.get(followerId).size()+ " people");
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(following.containsKey(followerId)){
            Set<Integer> people = following.get(followerId);
            if(people.contains(followeeId)){
                people.remove(followeeId);
                following.put(followerId,people);
            }
        }
    }
}

/**
 * Your Twitter object will be instantiated and called as such:
 * Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId);
 * List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId);
 * obj.unfollow(followerId,followeeId);
 */