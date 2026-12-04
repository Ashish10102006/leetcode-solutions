class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        
        int n=profit.length;

        // Step 1: Store jobs in a 2D array
        int jobs[][]=new int[n][3];

        for(int i=0;i<n;i++)
        {
            jobs[i] = new int[]{startTime[i], endTime[i], profit[i]};
        }

        // Step 2: Sort jobs by ending time
        Arrays.sort(jobs, (a,b) -> a[1] - b[1]);

        // Step 3: DP array
        int[] dp = new int[n + 1];

        // Step 4: Process each job
        for(int i=1;i<=n;i++)
        {
            int currStart = jobs[i-1][0];
            int currProfit = jobs[i-1][2];

            // Step 5: Binary Search
            int low = 0;
            int high = i - 2;
            int last = 0;

            while(low <= high)
            {
                int mid=(low+high)/2;
                
                if(jobs[mid][1]<= currStart)
                {
                    low=mid+1;
                    last=mid+1;
                }
                else high=mid-1;
            }
            // Step 6: Take or Skip
                int take = currProfit + dp[last];
                int skip = dp[i-1];

                dp[i]=Math.max(take,skip);
        }
        return dp[n];
    }
}