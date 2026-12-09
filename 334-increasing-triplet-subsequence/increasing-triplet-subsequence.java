class Solution {
    public boolean increasingTriplet(int[] nums) {
        int n = nums.length;
        if (n < 3) return false;
        
        int smaller = nums[0];
        int bestSmaller = nums[0];
        int candidate = Integer.MAX_VALUE;
        
        for (int i = 1; i < n; i++) {
            if (nums[i] > candidate) {
                return true;
            } else if (nums[i] <= smaller) {
                smaller = nums[i];
            } else {
                bestSmaller = smaller;
                candidate = nums[i];
            }
        }
        
        return false;
    }
}