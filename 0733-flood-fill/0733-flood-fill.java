class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length;

        int originalColor = image[sr][sc];
        // If both colours are same, no changes needed
        if (originalColor == color) {
            return image;
        }
        Stack<int[]> st = new Stack<>();
        st.push(new int[]{sr, sc});

        int[][] directions = {
            {1, 0},
            {-1, 0},
            {0, 1},
            {0, -1}
        };

        // Change starting cell's colour
        image[sr][sc] = color;

        while(!st.isEmpty())
        {
            int curr[]=st.pop();
            int row = curr[0];
            int col = curr[1];

            // Check boundaries and original colour
            for(int[] dir : directions) {

                int newRow = row + dir[0];
                int newCol = col + dir[1];
                
                if (newRow >= 0 && newRow < m &&
                    newCol >= 0 && newCol < n &&
                    image[newRow][newCol] == originalColor) {

                    image[newRow][newCol] = color;

                    st.push(new int[]{newRow, newCol});
                }
            }
        }

        return image;
    }
}
// One important point: Change the cell's colour when you push it into the stack. This prevents visiting the same cell repeatedly.