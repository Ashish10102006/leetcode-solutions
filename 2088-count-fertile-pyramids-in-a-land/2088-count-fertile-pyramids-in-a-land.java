class Solution {

    public int countInvertedPyramids(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;

        int result = 0;

        for(int i = 1; i < rows; i++) {

            for(int j = 1; j < cols - 1; j++) {

                if(grid[i][j] > 0 && grid[i-1][j] > 0) {

                    grid[i][j] = Math.min(
                        grid[i-1][j-1],
                        Math.min(grid[i-1][j], grid[i-1][j+1])
                    ) + 1;

                    result += grid[i][j] - 1;
                }
            }
        }

        return result;
    }

    public int countPyramids(int[][] grid) {

        int result = countInvertedPyramids(grid);

        // Restore original binary values
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] > 0)
                    grid[i][j] = 1;
            }
        }

        // Reverse the rows
        int left = 0;
        int right = grid.length - 1;

        while(left < right) {

            int[] temp = grid[left];
            grid[left] = grid[right];
            grid[right] = temp;

            left++;
            right--;
        }

        result += countInvertedPyramids(grid);

        return result;
    }
}