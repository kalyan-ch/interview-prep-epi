package org.wb.neetcodeOneFifty.BinarySearch;

import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;


public class TimeMap {

    Map<String, List<Pair>> timeMap = null;

    public TimeMap() {
        timeMap = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        var valueList = timeMap.getOrDefault(key, new ArrayList<Pair>());
        valueList.add(new Pair(timestamp, value));
        timeMap.put(key, valueList);
    }
    
    public String get(String key, int timestamp) {
        if(!timeMap.containsKey(key)) {
            return "";
        }
        var valueList = timeMap.get(key);
        var pair = binarySearch(valueList, timestamp);

        return pair == null ? "" : pair.value;
    }

    private Pair binarySearch(List<Pair> valueList, int target) {
        int l = 0, r = valueList.size() - 1;
        Pair result = null;
        
        while(l <= r) {
            int m = l + (r - l) / 2;

            if(valueList.get(m).timestamp <= target) {
                result = valueList.get(m);
                l = m + 1;
            } else {
                r = m - 1;
            }
        }
        return result;
    }

    class Pair {
        public int timestamp;
        public String value;

        public Pair(int timestamp, String value) {
            this.timestamp = timestamp;
            this.value = value;
        }
    }
}
