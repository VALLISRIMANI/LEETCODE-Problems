class Solution {
    public int equalPairs(int[][] grid) {
        int n = grid.length;
        Map<List<Integer>, Integer> rowsCount = new HashMap<>();

        for (int r = 0; r < n; r++) {
            List<Integer> row = new ArrayList<>();
            for (int c = 0; c < n; c++) {
                row.add(grid[r][c]);
            }
            rowsCount.put(row, rowsCount.getOrDefault(row, 0) + 1);
        }

        int pairs = 0;
        for (int c = 0; c < n; c++) {
            List<Integer> col = new ArrayList<>();
            for (int r = 0; r < n; r++) {
                col.add(grid[r][c]);
            }
            pairs += rowsCount.getOrDefault(col, 0);
        }

        return pairs;
    }
}