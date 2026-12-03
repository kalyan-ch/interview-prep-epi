package org.wb.neetcodeOneFifty.BinarySearch;

public class TimeBasedKeyValue {
    public static void main(String[] args) {
        var timeMap = new TimeMap();
        timeMap.set("alice", "happy", 1);
        System.out.println(timeMap.get("alice", 1));
        System.out.println(timeMap.get("alice", 2));
        timeMap.set("alice", "sad", 3);
        System.out.println(timeMap.get("alice", 3));
    }
}
