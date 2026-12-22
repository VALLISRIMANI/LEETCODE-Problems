class Solution {
    public String predictPartyVictory(String senate) {
        int n = senate.length();
        Deque<Integer> radiant = new ArrayDeque<>();
        Deque<Integer> dire = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (senate.charAt(i) == 'R') radiant.addLast(i);
            else dire.addLast(i);
        }

        while (!radiant.isEmpty() && !dire.isEmpty()) {
            int rIdx = radiant.pollFirst();
            int dIdx = dire.pollFirst();

            if (rIdx < dIdx) radiant.addLast(rIdx + n);
            else dire.addLast(dIdx + n);
        }

        return radiant.isEmpty() ? "Dire" : "Radiant";
    }
}