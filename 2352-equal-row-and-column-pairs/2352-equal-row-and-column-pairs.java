
import java.util.*;

class Solution {
    public int equalPairs(int[][] grid) {
        int n = grid.length;

        HashMap<String, Integer> map = new HashMap<>();

        // Store all rows
        for (int i = 0; i < n; i++) {
            String row = Arrays.toString(grid[i]);

            map.put(row, map.getOrDefault(row, 0) + 1);
        }

        int count = 0;

        // Traverse columns
        for (int j = 0; j < n; j++) {
            int[] col = new int[n];

            for (int i = 0; i < n; i++) {
                col[i] = grid[i][j];
            }

            String column = Arrays.toString(col);

            count += map.getOrDefault(column, 0);
        }

        return count;
    }
}
