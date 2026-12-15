class Solution {
    public int maxOperations(int[] nums, int k) {
        int operations = 0;
        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            int needed = k - num;
            if (map.containsKey(needed)) {
                operations++;
                map.put(needed, map.get(needed) - 1);

                if (map.get(needed) == 0) {
                    map.remove(needed);
                }
            } else {
                map.put(num, map.getOrDefault(num, 0) + 1);
            }
        }

        return operations;
    }
}