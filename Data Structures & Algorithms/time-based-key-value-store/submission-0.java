class TimeMap {
    Map<String, List<TimeEntry>> map;

    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        if (!map.containsKey(key)) {
            map.put(key, new ArrayList<>());
        }

        TimeEntry entry = new TimeEntry(value, timestamp);

        map.get(key).add(entry);
    }

    public String get(String key, int timestamp) {
        List<TimeEntry> list = map.get(key);

        if (list == null) {
            return "";
        }

        int left = 0;
        int right = list.size() - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (list.get(mid).timestamp() <= timestamp) {
                result = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        if (result == -1) {
            return "";
        }

        return list.get(result).value();
    }

    record TimeEntry(String value, int timestamp) {}
}
