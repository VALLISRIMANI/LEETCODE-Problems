class Solution {
    public int largestAltitude(int[] gain) {
        int altitude = 0;
        altitude = Math.max(altitude, gain[0]);

        for (int i = 1; i < gain.length; i++) {
            gain[i] = gain[i] + gain[i - 1];
            altitude = Math.max(altitude, gain[i]);
        }

        return altitude;
    }
}