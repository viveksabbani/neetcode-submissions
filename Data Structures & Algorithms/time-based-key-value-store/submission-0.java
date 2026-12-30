class TimeMap {
    Map<String, List<Pair<Integer,String>>> map;
    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        List<Pair<Integer,String>> cur = map.getOrDefault(key, new ArrayList<>());
        // List<String> temp = new ArrayList<>();
        // temp.add(value);
        // temp.add(String.valueOf(timestamp));
        cur.add(new Pair(timestamp,value));
        map.put(key,cur);
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key))
            return "";
        List<Pair<Integer,String>> cur = map.get(key);
        int l=0, r=cur.size()-1;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(cur.get(mid).getKey()<=timestamp)
                l=mid+1;
            else if(cur.get(mid).getKey()>timestamp)
                r=mid-1;
        }
        if(l<1)
            return "";
        return cur.get(l-1).getValue();
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */