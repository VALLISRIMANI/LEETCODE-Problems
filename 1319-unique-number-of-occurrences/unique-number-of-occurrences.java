class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        Set<Integer> seenCounts = new HashSet<>();
        for (int count : freq.values()) {
            if (!seenCounts.add(count)) {
                return false;
            }
        }

        return true;
    }
}