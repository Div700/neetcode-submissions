class TimeMap {
    Map<String,List<Pair<Integer,String>>> store;
    public TimeMap() {
        store = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        List<Pair<Integer,String>> existingList = store.get(key);
        if(existingList!=null) {
            existingList.add(new Pair<Integer,String>(timestamp,value));
        }
        else {
            List<Pair<Integer,String>> newList = new ArrayList<>();
            newList.add(new Pair<Integer,String>(timestamp,value));
            store.put(key,newList);
        }
    }
    
    public String get(String key, int timestamp) {
        String value = "";
        List<Pair<Integer,String>> existingList = store.get(key);
        if(existingList != null) {
            int right = existingList.size() - 1;
            int left = 0;
            Pair<Integer,String> lastPair = existingList.getLast();
            while(right>=left) {
                int mid = (right - (right-left)/2);
                Pair<Integer,String> pair = existingList.get(mid);
                if(pair.key <= timestamp) {
                    value = pair.value;
                    left = mid + 1;
                }
                else if(pair.key > timestamp) {
                    right = mid - 1;
                }
                else {
                    left = mid + 1;
                }
            }
        }
        return value;
    }

    class Pair<K,V> {
        K key;
        V value;

        Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
}
