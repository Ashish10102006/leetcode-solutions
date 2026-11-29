class Solution {
    public int eraseOverlapIntervals(int[][] arr) {
        Arrays.sort(arr, (a, b) -> a[0] - b[0]);
        int count = 0;
        int prevEnd = arr[0][1];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i][0] >= prevEnd) 
            { 
                prevEnd = arr[i][1];
            } 
            else 
            {
            count++;
            prevEnd = Math.min(prevEnd, arr[i][1]);
            }
        }
        return count;
    }
}