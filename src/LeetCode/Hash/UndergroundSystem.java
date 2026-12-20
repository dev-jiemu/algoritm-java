package src.LeetCode.Hash;

import java.util.HashMap;

// 1396. Design Underground System
// https://leetcode.com/problems/design-underground-system/description/
public class UndergroundSystem {
    class History { // 출발만 남김
        private String stationName;
        private int time;

        public History(String stationName, int time) {
            this.stationName = stationName;
            this.time = time;
        }
    }

    private HashMap<Integer, History> history;
    private HashMap<String, long[]> timetable; // String = start->end 형태

    public UndergroundSystem() {
        this.history = new HashMap<>();
        this.timetable = new HashMap<>();
    }

    public void checkIn(int id, String stationName, int t) {
        this.history.put(id, new History(stationName, t));
    }

    public void checkOut(int id, String stationName, int t) {
        History h = this.history.remove(id);
        String key = h.stationName + "->" + stationName;
        long[] record = this.timetable.computeIfAbsent(key, k -> new long[2]);
        record[0] += t - h.time;
        record[1]++;
    }

    public double getAverageTime(String startStation, String endStation) {
        long[] record = this.timetable.get(startStation + "->" + endStation);
        return (double) record[0] / record[1];
    }
}
